package lat.pam.droidcafe

import android.os.Bundle
import android.view.View
import android.widget.RadioButton // Penting! Pastikan ini diimpor
import android.widget.Toast // Penting! Pastikan ini diimpor
import androidx.appcompat.app.AppCompatActivity

class OrderActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order)
    }

    /**
     * Menangani klik pada RadioButton
     * Harus memiliki parameter View dan merupakan fungsi publik
     * agar bisa dipanggil dari atribut android:onClick di XML.
     */
    fun onRadioButtonClicked(view: View) {
        // Apakah tombol tersebut sekarang dicentang?
        val checked = (view as RadioButton).isChecked

        // Cek ID tombol mana yang diklik
        when (view.id) {
            R.id.sameday -> if (checked) // Layanan hari yang sama
                displayToast(getString(R.string.same_day_messenger_service))

            R.id.nextday -> if (checked) // Pengiriman hari berikutnya
                displayToast(getString(R.string.next_day_ground_delivery))

            R.id.pickup -> if (checked) // Ambil sendiri
                displayToast(getString(R.string.pick_up))

            else -> {}
        }
    }

    /**
     * Fungsi helper untuk menampilkan Toast
     */
    private fun displayToast(message: String) {
        Toast.makeText(
            applicationContext, message,
            Toast.LENGTH_SHORT
        ).show()
    }
}