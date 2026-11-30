package es.iesoretania.ejercicionavigationcomponentobjeto.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import es.iesoretania.ejercicionavigationcomponentobjeto.R
import es.iesoretania.ejercicionavigationcomponentobjeto.databinding.FragmentSegundoBinding

class SegundoFragment : Fragment() {
    private var _binding: FragmentSegundoBinding? = null
    private val binding: FragmentSegundoBinding
        get() = checkNotNull(_binding)

    private val args: SegundoFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSegundoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val persona = args.persona
        binding.tvNombre.text = getString(R.string.dato_nombre, persona.nombre)
        binding.tvApellidos.text = getString(R.string.dato_apellidos, persona.apellidos)
        binding.tvTelefono.text = getString(R.string.dato_telefono, persona.telefono)

        binding.btnContinuar.setOnClickListener {
            val direccion = SegundoFragmentDirections
                .actionSegundoFragmentToTercerFragment()
            findNavController().navigate(direccion)
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
