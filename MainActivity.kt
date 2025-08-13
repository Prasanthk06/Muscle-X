package com.example.lab6

import android.content.Intent
import android.os.Bundle
import android.view.ContextMenu
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.PopupMenu
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Register context menu for workout item
        val workoutTv = findViewById<TextView>(R.id.tv_workout_item)
        registerForContextMenu(workoutTv)

        // Popup menu on more button
        val moreBtn = findViewById<ImageButton>(R.id.btn_more)
        moreBtn.setOnClickListener { anchor ->
            val popup = PopupMenu(this, anchor)
            popup.menuInflater.inflate(R.menu.popup_menu, popup.menu)
            popup.setOnMenuItemClickListener { menuItem ->
                when (menuItem.itemId) {
                    R.id.menu_fav -> {
                        Snackbar.make(anchor, "Added to Favorites", Snackbar.LENGTH_SHORT).show()
                        true
                    }
                    R.id.menu_share -> {
                        val share = Intent().apply {
                            action = Intent.ACTION_SEND
                            putExtra(Intent.EXTRA_TEXT, "Check out this workout: Chest Day - MuscleX")
                            type = "text/plain"
                        }
                        startActivity(Intent.createChooser(share, "Share via"))
                        true
                    }
                    R.id.menu_download -> {
                        Snackbar.make(anchor, "Downloading plan...", Snackbar.LENGTH_SHORT).show()
                        true
                    }
                    else -> false
                }
            }
            popup.show()
        }
    }

    // Options menu (app bar)
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_workouts -> {
                startActivity(Intent(this, WorkoutsActivity::class.java))
                true
            }
            R.id.menu_profile -> {
                startActivity(Intent(this, ProfileActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    // Context menu creation
    override fun onCreateContextMenu(
        menu: ContextMenu,
        v: View,
        menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        super.onCreateContextMenu(menu, v, menuInfo)
        menuInflater.inflate(R.menu.context_menu, menu)
    }

    override fun onContextItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_edit -> {
                Snackbar.make(findViewById(R.id.root_layout), "Edit workout", Snackbar.LENGTH_SHORT).show()
                true
            }
            R.id.menu_delete -> {
                Snackbar.make(findViewById(R.id.root_layout), "Delete workout", Snackbar.LENGTH_SHORT).show()
                true
            }
            R.id.menu_done -> {
                Snackbar.make(findViewById(R.id.root_layout), "Marked as Done", Snackbar.LENGTH_SHORT).show()
                true
            }
            else -> super.onContextItemSelected(item)
        }
    }
}