package com.example.pract18zad2

import android.os.Bundle
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import android.view.Menu
import android.view.MenuItem
import android.view.View
import com.example.pract18zad2.databinding.ActivityMainBinding
import android.widget.Button

class MainActivity : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val defaultSnackbarButton: Button = findViewById(R.id.default_snacbar_txt)
        val actionSnackbarButton: Button = findViewById(R.id.call_action_snacbar_txt)
        val customSnackbarButton: Button = findViewById(R.id.custom_snacbar_txt)

        defaultSnackbarButton.setOnClickListener{
            Snackbar.make(binding.root, getString(R.string.default_snacbar_txt), Snackbar.LENGTH_SHORT).show()
        }
        actionSnackbarButton.setOnClickListener{
            Snackbar.make(binding.root, getString(R.string.call_action_snacbar_txt), Snackbar.LENGTH_SHORT).setAction("Action", View.OnClickListener {
                Snackbar.make(binding.root, "Action click", Snackbar.LENGTH_SHORT).show()
            }).show()
        }
        customSnackbarButton.setOnClickListener{
            val snackbar = Snackbar.make(binding.root, getString(R.string.custom_snacbar_txt), Snackbar.LENGTH_INDEFINITE)
            snackbar.setAction("Dismiss"){
                snackbar.dismiss()
            }
            snackbar.show()
        }
    }
}