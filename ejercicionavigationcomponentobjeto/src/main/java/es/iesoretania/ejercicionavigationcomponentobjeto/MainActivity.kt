package es.iesoretania.ejercicionavigationcomponentobjeto

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import es.iesoretania.ejercicionavigationcomponentobjeto.databinding.ActivityMainBinding
import kotlin.math.roundToInt

class MainActivity : AppCompatActivity() {
    private var _binding: ActivityMainBinding? = null
    private val binding: ActivityMainBinding
        get() = checkNotNull(_binding)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        _binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, windowInsets ->
            val insets = windowInsets.getInsets(
                WindowInsetsCompat.Type.systemBars() or
                    WindowInsetsCompat.Type.displayCutout()
            )
            val extraMargin = (16 * resources.displayMetrics.density).roundToInt()

            view.setPadding(
                insets.left + extraMargin,
                insets.top + extraMargin,
                insets.right + extraMargin,
                insets.bottom + extraMargin
            )
            windowInsets
        }
    }

    override fun onDestroy() {
        _binding = null
        super.onDestroy()
    }
}
