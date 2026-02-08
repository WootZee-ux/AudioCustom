package ro.uta.daniel.audiocustom

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment

class BookingFragment : Fragment(R.layout.fragment_booking) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etName = view.findViewById<EditText>(R.id.etName)
        val etPhone = view.findViewById<EditText>(R.id.etPhone)
        val etDate = view.findViewById<EditText>(R.id.etDate)
        val spServiceType = view.findViewById<Spinner>(R.id.spServiceType)
        val etService = view.findViewById<EditText>(R.id.etService)
        val cbPremium = view.findViewById<CheckBox>(R.id.cbPremium)
        val btnEstimate = view.findViewById<Button>(R.id.btnEstimate)
        val tvEstimate = view.findViewById<TextView>(R.id.tvEstimate)
        val btnSubmit = view.findViewById<Button>(R.id.btnSubmit)

        ArrayAdapter.createFromResource(
            requireContext(),
            R.array.service_options,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spServiceType.adapter = adapter
        }

        btnEstimate.setOnClickListener {
            val selectedService = spServiceType.selectedItem.toString()
            val basePrice = when (selectedService) {
                "Instalare sistem audio auto" -> 600
                "Insonorizare habitaclu" -> 400
                "Upgrade difuzoare & amplificator" -> 750
                "Tuning DSP & calibrare" -> 350
                "Consultanta configurare" -> 200
                else -> 350
            }
            val durationMinutes = when (selectedService) {
                "Instalare sistem audio auto" -> 180
                "Insonorizare habitaclu" -> 150
                "Upgrade difuzoare & amplificator" -> 200
                "Tuning DSP & calibrare" -> 90
                "Consultanta configurare" -> 45
                else -> 90
            }
            val premiumFee = if (cbPremium.isChecked) 150 else 0
            val total = basePrice + premiumFee
            val premiumLabel = if (cbPremium.isChecked) " (premium)" else ""
            tvEstimate.text = "Estimare: $selectedService$premiumLabel • ${durationMinutes} min • $total lei"
        }

        btnSubmit.setOnClickListener {
            val name = etName.text.toString().trim()
            val phone = etPhone.text.toString().trim()
            val date = etDate.text.toString().trim()
            val selectedService = spServiceType.selectedItem.toString()
            val details = etService.text.toString().trim()

            // Validare simpla (pentru prezentare)
            if (name.isEmpty() || phone.isEmpty() || date.isEmpty()) {
                Toast.makeText(requireContext(), "Completeaza toate campurile.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Confirmare (simulam trimiterea cererii)
            Toast.makeText(
                requireContext(),
                "Cerere trimisa: $selectedService pe $date. Detalii: ${if (details.isBlank()) "fara detalii" else details}. Te contactam la $phone.",
                Toast.LENGTH_LONG
            ).show()

            // Reset formular
            etName.setText("")
            etPhone.setText("")
            etDate.setText("")
            etService.setText("")
            cbPremium.isChecked = false
            tvEstimate.text = ""
        }
    }
}
