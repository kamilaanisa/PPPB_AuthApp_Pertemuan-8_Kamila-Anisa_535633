import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.authapp.Contact
import com.example.authapp.ContactAdapter
import com.example.authapp.LoginActivity
import com.example.authapp.PrefManager
import com.example.authapp.databinding.ActivityMainBinding
import com.example.authapp.R

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var prefManager: PrefManager
    private lateinit var contactAdapter: ContactAdapter
    private val contactList = mutableListOf<Contact>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefManager = PrefManager.getInstance(this)
        checkLoginStatus()

        // Setup RecyclerView
        setupRecyclerView()

        // Load dummy data
        loadDummyContacts()
    }

    private fun setupRecyclerView() {
        contactAdapter = ContactAdapter(contactList)
        binding.recyclerViewContacts.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = contactAdapter
        }
    }

    private fun loadDummyContacts() {
        contactList.clear()
        contactList.addAll(
            listOf(
                Contact(1, "Ahmad Fauzi", "ahmad.fauzi@email.com", "081234567890"),
                Contact(2, "Siti Nurhaliza", "siti.nurhaliza@email.com", "081234567891"),
                Contact(3, "Budi Santoso", "budi.santoso@email.com", "081234567892"),
                Contact(4, "Dewi Lestari", "dewi.lestari@email.com", "081234567893"),
                Contact(5, "Eko Prasetyo", "eko.prasetyo@email.com", "081234567894"),
                Contact(6, "Fitri Handayani", "fitri.handayani@email.com", "081234567895"),
                Contact(7, "Gilang Ramadhan", "gilang.ramadhan@email.com", "081234567896"),
                Contact(8, "Hani Wijaya", "hani.wijaya@email.com", "081234567897"),
                Contact(9, "Irfan Hakim", "irfan.hakim@email.com", "081234567898"),
                Contact(10, "Joko Widodo", "joko.widodo@email.com", "081234567899")
            )
        )
        contactAdapter.notifyDataSetChanged()
    }

    private fun checkLoginStatus() {
        val isLoggedIn = prefManager.isLoggedIn()
        if (!isLoggedIn) {
            startActivity(Intent(this@MainActivity, LoginActivity::class.java))
            finish()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_profile -> {
                startActivity(Intent(this@MainActivity, ProfileActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}