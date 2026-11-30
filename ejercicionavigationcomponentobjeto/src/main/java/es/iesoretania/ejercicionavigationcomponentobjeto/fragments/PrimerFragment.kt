package es.iesoretania.ejercicionavigationcomponentobjeto.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import es.iesoretania.ejercicionavigationcomponentobjeto.Persona
import es.iesoretania.ejercicionavigationcomponentobjeto.R
import es.iesoretania.ejercicionavigationcomponentobjeto.databinding.FragmentPrimerBinding

class PrimerFragment : Fragment() {
    private var _binding: FragmentPrimerBinding? = null
    private val binding: FragmentPrimerBinding
        get() = checkNotNull(_binding)

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPrimerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.btnEnviar.setOnClickListener {
            val nombre = binding.etNombre.text?.toString()?.trim().orEmpty()
            val apellidos = binding.etApellidos.text?.toString()?.trim().orEmpty()
            val telefono = binding.etTelefono.text?.toString()?.trim().orEmpty()

            val campos = listOf(
                binding.tilNombre to nombre,
                binding.tilApellidos to apellidos,
                binding.tilTelefono to telefono
            )
            campos.forEach { (campo, valor) ->
                campo.error = if (valor.isBlank()) {
                    getString(R.string.error_campo_obligatorio)
                } else {
                    null
                }
            }

            val primerCampoVacio = campos.firstOrNull { (_, valor) -> valor.isBlank() }
            if (primerCampoVacio != null) {
                primerCampoVacio.first.editText?.requestFocus()
                return@setOnClickListener
            }

            val persona = Persona(
                nombre = nombre,
                apellidos = apellidos,
                telefono = telefono
            )
            val direccion = PrimerFragmentDirections
                .actionPrimerFragmentToSegundoFragment(persona)
            findNavController().navigate(direccion)
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
