package ro.uta.daniel.audiocustom

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment

class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        Toast.makeText(requireContext(), "Bine ai venit la Audio Custom Studio!", Toast.LENGTH_SHORT).show()

        val btnContact = view.findViewById<Button>(R.id.btnContact)
        btnContact.setOnClickListener {
            Toast.makeText(requireContext(), "Iti trimitem rapid detaliile de contact.", Toast.LENGTH_SHORT).show()
        }

        val btnExitApp = view.findViewById<Button>(R.id.btnExitApp)
        btnExitApp.setOnClickListener {
            requireActivity().finishAffinity()
        }
    }
}
