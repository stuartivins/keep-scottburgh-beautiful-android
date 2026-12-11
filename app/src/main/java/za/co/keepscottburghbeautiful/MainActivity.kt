
package za.co.keepscottburghbeautiful

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(17, 62, 75))
        }

        val background = ImageView(this).apply {
            setImageResource(R.drawable.scottburgh_original_background)
            scaleType = ImageView.ScaleType.CENTER_CROP
            contentDescription = "Scottburgh beachfront"
        }

        root.addView(background, LinearLayout.LayoutParams(
            -1, dp(220)
        ))

        val scroll = ScrollView(this)

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(16), dp(12), dp(16), dp(24))
        }

        val heading = makeText(
            "KEEP SCOTTBURGH\nBEAUTIFUL", 27f, Color.WHITE, true
        )
        heading.gravity = Gravity.CENTER
        content.addView(heading)

        val slogan = makeText(
            "Our town. Our pride.", 25f, Color.WHITE, true
        )
        slogan.gravity = Gravity.CENTER
        slogan.setPadding(0, dp(12), 0, dp(20))
        content.addView(slogan)

        val items = listOf(
            Pair("🚧", "Report a\nproblem"),
            Pair("🗺️", "Community\nmap"),
            Pair("📰", "Latest updates"),
            Pair("🌳", "Community\nprojects"),
            Pair("📅", "Upcoming\nevents"),
            Pair("🤝", "Become a\nvolunteer")
        )

        for (i in items.indices step 2) {
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
            }

            row.addView(
                makeCard(items[i]),
                LinearLayout.LayoutParams(0, dp(132), 1f).apply {
                    marginEnd = dp(7)
                    bottomMargin = dp(10)
                }
            )

            row.addView(
                makeCard(items[i + 1]),
                LinearLayout.LayoutParams(0, dp(132), 1f).apply {
                    marginStart = dp(7)
                    bottomMargin = dp(10)
                }
            )

            content.addView(row)
        }

        val footer = makeText(
            "KEEP SCOTTBURGH BEAUTIFUL", 12f, Color.WHITE, true
        )
        footer.gravity = Gravity.CENTER
        footer.setPadding(0, dp(15), 0, 0)
        content.addView(footer)

        scroll.addView(content)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        setContentView(root)
    }

    private fun makeCard(item: Pair<String, String>): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(8), dp(10), dp(8), dp(10))

            background = GradientDrawable().apply {
                cornerRadius = dp(20).toFloat()
                setColor(Color.WHITE)
            }

            val icon = makeText(item.first, 32f, Color.BLACK, false)
            icon.gravity = Gravity.CENTER
            addView(icon)

            val label = makeText(
                item.second, 17f, Color.rgb(20, 60, 70), true
            )
            label.gravity = Gravity.CENTER
            label.setPadding(0, dp(8), 0, 0)
            addView(label)

            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    item.second.replace("\n", " ") + " — coming soon",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun makeText(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) {
                typeface = Typeface.DEFAULT_BOLD
            }
        }
    }

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }
}
