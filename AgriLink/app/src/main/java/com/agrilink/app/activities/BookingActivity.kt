package com.agrilink.app.activities

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.agrilink.app.databinding.ActivityBookingBinding
import com.agrilink.app.models.Booking
import com.agrilink.app.models.Notification
import com.agrilink.app.models.NotificationType
import com.agrilink.app.models.Tractor
import com.agrilink.app.utils.Constants
import com.agrilink.app.utils.PreferenceManager
import com.agrilink.app.utils.Resource
import com.agrilink.app.utils.ValidationUtils
import com.agrilink.app.utils.hide
import com.agrilink.app.utils.show
import com.agrilink.app.utils.showSnackbar
import com.agrilink.app.utils.trimText
import com.agrilink.app.viewmodels.BookingViewModel
import com.agrilink.app.viewmodels.NotificationViewModel
import com.agrilink.app.viewmodels.UserViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

/**
 * BookingActivity lets a farmer submit a tractor service booking request.
 * Includes service type, farm size, date picker, and description.
 */
class BookingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBookingBinding
    private val bookingViewModel: BookingViewModel by viewModels()
    private val notificationViewModel: NotificationViewModel by viewModels()
    private val userViewModel: UserViewModel by viewModels()
    private lateinit var prefManager: PreferenceManager
    private var tractor: Tractor? = null
    private var selectedDate = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefManager = PreferenceManager(this)
        tractor = intent.getParcelableExtra(Constants.EXTRA_TRACTOR)

        setupDropdowns()
        setupDatePicker()
        setupToolbar()
        populateTractorInfo()
        loadFarmerProfile()
        observeViewModel()

        binding.btnSubmitBooking.setOnClickListener {
            if (validateInputs()) submitBooking()
        }
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener { finish() }
    }

    /**
     * Populates the tractor information summary card.
     */
    private fun populateTractorInfo() {
        tractor?.let {
            binding.tvTractorName.text = it.tractorName
            binding.tvOwnerName.text = "Owner: ${it.ownerName}"
            binding.tvPriceInfo.text = "KES ${it.pricePerAcre}/acre • KES ${it.pricePerHour}/hr"
        }
    }

    /**
     * Loads the farmer's saved county as default.
     */
    private fun loadFarmerProfile() {
        userViewModel.loadUser(prefManager.userId)
        userViewModel.userDetail.observe(this) { resource ->
            if (resource is Resource.Success) {
                binding.actvCounty.setText(resource.data.county, false)
            }
        }
    }

    private fun setupDropdowns() {
        // Service type dropdown
        val serviceAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, Constants.SERVICE_TYPES)
        binding.actvServiceType.setAdapter(serviceAdapter)

        // County dropdown
        val countyAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, Constants.COUNTIES)
        binding.actvCounty.setAdapter(countyAdapter)
    }

    /**
     * Sets up the date picker dialog for preferred date selection.
     */
    private fun setupDatePicker() {
        binding.etPreferredDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            DatePickerDialog(
                this,
                { _, year, month, day ->
                    val cal = Calendar.getInstance().apply { set(year, month, day) }
                    val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
                    selectedDate = sdf.format(cal.time)
                    binding.etPreferredDate.setText(selectedDate)
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).apply {
                // Minimum date is today
                datePicker.minDate = System.currentTimeMillis()
            }.show()
        }
    }

    /**
     * Validates all booking form fields.
     */
    private fun validateInputs(): Boolean {
        val serviceValid = ValidationUtils.validateRequired(
            binding.serviceTypeLayout, binding.actvServiceType.trimText(), "Service type"
        )
        val farmSizeValid = ValidationUtils.validatePositiveNumber(
            binding.farmSizeLayout, binding.etFarmSize.trimText(), "Farm size"
        )
        val countyValid = ValidationUtils.validateRequired(
            binding.countyLayout, binding.actvCounty.trimText(), "County"
        )
        val dateValid = ValidationUtils.validateRequired(
            binding.dateLayout, binding.etPreferredDate.trimText(), "Preferred date"
        )
        return serviceValid && farmSizeValid && countyValid && dateValid
    }

    /**
     * Creates the Booking object and submits it via ViewModel.
     */
    private fun submitBooking() {
        val t = tractor ?: return
        val farmSize = binding.etFarmSize.trimText().toDoubleOrNull() ?: 0.0
        val estimatedCost = farmSize * t.pricePerAcre

        val booking = Booking(
            farmerId = prefManager.userId,
            tractorId = t.tractorId,
            tractorName = t.tractorName,
            ownerId = t.ownerId,
            ownerName = t.ownerName,
            serviceType = binding.actvServiceType.trimText(),
            farmSize = farmSize,
            county = binding.actvCounty.trimText(),
            village = binding.etVillage.trimText(),
            preferredDate = selectedDate,
            description = binding.etDescription.trimText(),
            totalAmount = estimatedCost
        )
        bookingViewModel.createBooking(booking)
    }

    private fun observeViewModel() {
        bookingViewModel.createBookingState.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.show()
                    binding.btnSubmitBooking.isEnabled = false
                }
                is Resource.Success -> {
                    binding.progressBar.hide()
                    // Send notification to tractor owner
                    sendOwnerNotification(resource.data)
                    finish()
                }
                is Resource.Error -> {
                    binding.progressBar.hide()
                    binding.btnSubmitBooking.isEnabled = true
                    binding.root.showSnackbar(resource.message)
                }
            }
        }
    }

    /**
     * Sends an in-app notification to the tractor owner about the new booking.
     */
    private fun sendOwnerNotification(bookingId: String) {
        val t = tractor ?: return
        val notification = Notification(
            userId = t.ownerId,
            title = "New Booking Request",
            message = "You have a new booking request for ${t.tractorName}",
            type = NotificationType.NEW_BOOKING_AVAILABLE,
            bookingId = bookingId
        )
        notificationViewModel.sendNotification(notification)
    }
}
