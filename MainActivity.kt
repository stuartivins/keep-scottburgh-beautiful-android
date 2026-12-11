
package za.co.keepscottburghbeautiful

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 40, 28, 28)
            setBackgroundColor(Color.rgb(245, 248, 245))
        }

        val title = TextView(this).apply {
            text = "KEEP SCOTTBURGH BEAUTIFUL"
            textSize = 25f
            setTextColor(Color.rgb(25, 100, 65))
            gravity = Gravity.CENTER
            setPadding(0, 20, 0, 12)
        }

        layout.addView(title)

        val subtitle = TextView(this).apply {
            text = "Our community. Our town. Our future."
            textSize = 16f
            gravity = Gravity.CENTER
            setTextColor(Color.DKGRAY)
            setPadding(0, 10, 0, 30)
        }

        layout.addView(subtitle)

        addMenuButton(layout, "REPORT A PROBLEM")
        addMenuButton(layout, "COMMUNITY MAP")
        addMenuButton(layout, "LATEST UPDATES")
        addMenuButton(layout, "COMMUNITY PROJECTS")
        addMenuButton(layout, "UPCOMING EVENTS")
        addMenuButton(layout, "BECOME A VOLUNTEER")

        setContentView(layout)
    }

    private fun addMenuButton(
        layout: LinearLayout,
        label: String
    ) {
        val button = Button(this).apply {
            text = label
            textSize = 15f
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "$label coming soon",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        layout.addView(
            button,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                65
            ).apply {
                bottomMargin = 12
            }
        )
    }
}

