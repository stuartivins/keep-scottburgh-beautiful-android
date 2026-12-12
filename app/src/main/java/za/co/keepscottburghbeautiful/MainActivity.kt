package za.co.keepscottburghbeautiful

import android.app.Activity
import android.app.AlertDialog
import android.content.ClipData
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Bundle
import android.text.InputType
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private val emailAddress = "keepscottburghbeautiful@gmail.com"
    private val website = "https://keepscottburghbeautiful.co.za/"
    private val projectsUrl = "https://keepscottburghbeautiful.co.za/projects/"
    private val whatsappUrl = "https://wa.me/27658382301"
    private var selectedPhoto: Uri? = null
    private var photoButton: Button? = null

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
        root.addView(background, LinearLayout.LayoutParams(-1, dp(220)))

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(16), dp(12), dp(16), dp(24))
        }

        val heading = makeText("KEEP SCOTTBURGH\nBEAUTIFUL", 27f, Color.WHITE, true)
        heading.gravity = Gravity.CENTER
        content.addView(heading)

        val slogan = makeText("Our town. Our pride.", 25f, Color.WHITE, true)
        slogan.gravity = Gravity.CENTER
        slogan.setPadding(0, dp(12), 0, dp(20))
        content.addView(slogan)

        val items = listOf(
            Pair("🚧", "Report a\nproblem"),
            Pair("🗺️", "Community\nmap"),
            Pair("📰", "Latest updates"),
            Pair("🌳", "Community\nprojects"),
            Pair("📅", "Upcoming\nevents"),
            Pair("🤝", "Become a\nvolunteer"),
            Pair("🇿🇦", "South Africa\nLive")
        )

        for (i in items.indices step 2) {
            val row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
            row.addView(makeCard(items[i]), LinearLayout.LayoutParams(0, dp(132), 1f).apply {
                marginEnd = dp(7); bottomMargin = dp(10)
            })
            row.addView(makeCard(items[i + 1]), LinearLayout.LayoutParams(0, dp(132), 1f).apply {
                marginStart = dp(7); bottomMargin = dp(10)
            })
            content.addView(row)
        }

        // A full-width shortcut for the official live Scottburgh beach camera.
        content.addView(
            makeCard(Pair("📹", "LIVE BEACH CAM")),
            LinearLayout.LayoutParams(-1, dp(104)).apply {
                bottomMargin = dp(10)
            }
        )

        val contactTitle = makeText("GET IN TOUCH", 16f, Color.WHITE, true)
        contactTitle.gravity = Gravity.CENTER
        contactTitle.setPadding(0, dp(12), 0, dp(8))
        content.addView(contactTitle)

        val contactRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
        }
        contactRow.addView(makeContactButton("WhatsApp KSB") { openUrl(whatsappUrl) },
            LinearLayout.LayoutParams(0, dp(48), 1f).apply { marginEnd = dp(6) })
        contactRow.addView(makeContactButton("KSB Website") { openUrl(website) },
            LinearLayout.LayoutParams(0, dp(48), 1f).apply { marginStart = dp(6) })
        content.addView(contactRow)

        val phone = makeText("WhatsApp: 065 838 2301", 13f, Color.WHITE, false)
        phone.gravity = Gravity.CENTER
        phone.setPadding(0, dp(10), 0, 0)
        content.addView(phone)

        val footer = makeText("KEEP SCOTTBURGH BEAUTIFUL", 12f, Color.WHITE, true)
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

            val label = makeText(item.second, 17f, Color.rgb(20, 60, 70), true)
            label.gravity = Gravity.CENTER
            label.setPadding(0, dp(8), 0, 0)
            addView(label)

            setOnClickListener {
                when (item.second.replace("\n", " ")) {
                    "Report a problem" -> showReportForm()
                    "Community map" -> openUrl("https://www.google.com/maps/search/?api=1&query=Scottburgh+KwaZulu-Natal")
                    "Latest updates" -> openUrl(website)
                    "Community projects" -> showProjects()
                    "Upcoming events" -> openUrl(website)
                    "Become a volunteer" -> showVolunteerForm()
                    "South Africa Live" -> showSouthAfricaLive()
                }
            }
        }
    }

    private fun showReportForm() {
        selectedPhoto = null
        val form = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(8), dp(20), dp(4))
        }
        val name = field("Your name (optional)")
        val contact = field("Your phone or email (optional)")
        val location = field("Problem location / street (optional)")
        val category = field("Problem category (e.g. litter, pothole, overgrown area)")
        val description = field("Describe the problem")
        description.minLines = 3
        description.gravity = Gravity.TOP
        description.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_MULTI_LINE

        form.addView(name); form.addView(contact); form.addView(location)
        form.addView(category); form.addView(description)

        photoButton = Button(this).apply {
            text = "Add a photo (optional)"
            setOnClickListener {
                val intent = Intent(Intent.ACTION_GET_CONTENT).apply { type = "image/*" }
                startActivityForResult(Intent.createChooser(intent, "Choose a photo"), 1001)
            }
        }
        form.addView(photoButton)

        val scroll = ScrollView(this).apply { addView(form) }
        AlertDialog.Builder(this)
            .setTitle("Report a problem")
            .setMessage("Please provide details. Your email app will open so you can review and send the report.")
            .setView(scroll)
            .setNegativeButton("Cancel", null)
            .setPositiveButton("Continue") { _, _ ->
                if (category.text.isBlank() || description.text.isBlank()) {
                    Toast.makeText(this, "Please enter a category and description.", Toast.LENGTH_LONG).show()
                } else {
                    val body = "COMMUNITY PROBLEM REPORT\n\nName: ${name.text}\nContact: ${contact.text}\nLocation: ${location.text}\nCategory: ${category.text}\n\nDescription:\n${description.text}"
                    sendEmail("KSB community problem report", body, selectedPhoto)
                }
            }.show()
    }

    private fun showVolunteerForm() {
        val form = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(8), dp(20), dp(4))
        }
        val name = field("Your name")
        val contact = field("Phone or email")
        val availability = field("When are you available?")
        val message = field("How would you like to help?")
        message.minLines = 3
        message.gravity = Gravity.TOP
        message.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_MULTI_LINE
        form.addView(name); form.addView(contact); form.addView(availability); form.addView(message)

        AlertDialog.Builder(this)
            .setTitle("Become a volunteer")
            .setMessage("Send us your details and we will be in touch.")
            .setView(form)
            .setNegativeButton("Cancel", null)
            .setPositiveButton("Continue") { _, _ ->
                if (name.text.isBlank() || contact.text.isBlank()) {
                    Toast.makeText(this, "Please enter your name and contact details.", Toast.LENGTH_LONG).show()
                } else {
                    val body = "VOLUNTEER ENQUIRY\n\nName: ${name.text}\nContact: ${contact.text}\nAvailability: ${availability.text}\n\nHow I would like to help:\n${message.text}"
                    sendEmail("KSB volunteer enquiry", body, null)
                }
            }.show()
    }

    private fun showSouthAfricaLive() {
        val categories = arrayOf(
            "🏖️  Beaches & Surf",
            "🦁  Wildlife & Safari",
            "🚦  Traffic & Roads",
            "🏙️  Cities & Towns",
            "🌿  Nature & Scenery",
            "🐦  Birds & Conservation"
        )
        AlertDialog.Builder(this)
            .setTitle("🇿🇦 South Africa Live")
            .setItems(categories) { _, which ->
                showLiveCameras(categories[which].substringAfter("  "))
            }
            .setNegativeButton("Close", null)
            .show()
    }

    private fun showLiveCameras(category: String) {
        val cameras = when (category) {
            "Beaches & Surf" -> arrayOf(
                "Clifton 4th Beach — Cape Town",
                "Jeffreys Bay — Supertubes",
                "Muizenberg — Wave Watchers"
            )
            "Wildlife & Safari" -> arrayOf(
                "Djuma Cam — Gowrie Dam",
                "Tembe Elephant Park",
                "Kalahari Salt Pan",
                "Olifants River — Greater Kruger",
                "Nkorho Bush Lodge",
                "Rosie's Pan — Greater Kruger",
                "Cat Eye — Naledi Lodge",
                "Wild Africa Live"
            )
            "Cities & Towns" -> arrayOf(
                "Sea Point & Lion's Head — Cape Town"
            )
            "Nature & Scenery" -> arrayOf(
                "Lisbon Falls — Mpumalanga"
            )
            "Birds & Conservation" -> arrayOf(
                "Black Eagle Nest Cam — South Africa"
            )
            else -> emptyArray()
        }
        val urls = when (category) {
            "Beaches & Surf" -> arrayOf(
                "https://www.youtube.com/watch?v=IGu55JrxyHU",
                "https://www.youtube.com/watch?v=4Zu64CmAjMo",
                "https://www.youtube.com/watch?v=QGvjAPzImR8"
            )
            "Wildlife & Safari" -> arrayOf(
                "https://www.youtube.com/watch?v=iUdDKf9aDUU",
                "https://www.youtube.com/watch?v=0P_LBKqVbfs",
                "https://www.youtube.com/watch?v=ZVRUiKmCs84",
                "https://www.youtube.com/watch?v=NapztoCaKFY",
                "https://www.youtube.com/watch?v=dIChLG4_WNs",
                "https://www.youtube.com/watch?v=Cq2qCph6Lx8",
                "https://www.youtube.com/watch?v=QGvjAPzImR8",
                "https://www.youtube.com/watch?v=qpukdDslCjk"
            )
            "Cities & Towns" -> arrayOf(
                "https://www.youtube.com/watch?v=4Zu64CmAjMo"
            )
            "Nature & Scenery" -> arrayOf(
                "https://www.youtube.com/watch?v=0P_LBKqVbfs"
            )
            "Birds & Conservation" -> arrayOf(
                "https://www.youtube.com/watch?v=_xhLV-TJpd8"
            )
            else -> emptyArray()
        }

        if (cameras.isEmpty()) {
            AlertDialog.Builder(this)
                .setTitle(category)
                .setMessage("No camera links have been added to this category yet.")
                .setPositiveButton("OK", null)
                .show()
            return
        }

        AlertDialog.Builder(this)
            .setTitle(category + " — Live feeds")
            .setItems(cameras) { _, which -> openUrl(urls[which]) }
            .setNegativeButton("Back") { _, _ -> showSouthAfricaLive() }
            .show()
    }

    private fun showProjects() {
        val options = arrayOf(
            "Community projects on the KSB website",
            "Verge Challenge",
            "Contact KSB about a project"
        )
        AlertDialog.Builder(this)
            .setTitle("Community projects")
            .setItems(options) { _, which ->
                when (which) {
                    0 -> openUrl(projectsUrl)
                    1 -> openUrl("https://keepscottburghbeautiful.co.za/verge-challenge-community-competition/")
                    2 -> sendEmail("Enquiry about KSB community projects", "Hello KSB,\n\nI would like more information about your community projects.", null)
                }
            }
            .setNegativeButton("Close", null)
            .show()
    }

    private fun sendEmail(subject: String, body: String, attachment: Uri?) {
        try {
            val intent = if (attachment == null) {
                Intent(Intent.ACTION_SENDTO).apply {
                    data = Uri.parse("mailto:$emailAddress")
                    putExtra(Intent.EXTRA_EMAIL, arrayOf(emailAddress))
                    putExtra(Intent.EXTRA_SUBJECT, subject)
                    putExtra(Intent.EXTRA_TEXT, body)
                }
            } else {
                Intent(Intent.ACTION_SEND).apply {
                    type = "image/*"
                    putExtra(Intent.EXTRA_EMAIL, arrayOf(emailAddress))
                    putExtra(Intent.EXTRA_SUBJECT, subject)
                    putExtra(Intent.EXTRA_TEXT, body)
                    putExtra(Intent.EXTRA_STREAM, attachment)
                    clipData = ClipData.newUri(contentResolver, "Report photo", attachment)
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
            }
            startActivity(Intent.createChooser(intent, "Send to Keep Scottburgh Beautiful"))
        } catch (e: Exception) {
            Toast.makeText(this, "No email app found. Please install or set up an email app.", Toast.LENGTH_LONG).show()
        }
    }

    @Deprecated("Deprecated in Android")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 1001 && resultCode == RESULT_OK) {
            selectedPhoto = data?.data
            photoButton?.text = if (selectedPhoto != null) "Photo selected — tap to change" else "Add a photo (optional)"
        }
    }

    private fun field(hintText: String): EditText {
        return EditText(this).apply {
            hint = hintText
            textSize = 15f
            setSingleLine(false)
            setPadding(dp(10), dp(8), dp(10), dp(8))
        }
    }

    private fun makeContactButton(label: String, action: () -> Unit): Button {
        return Button(this).apply {
            text = label
            isAllCaps = false
            setOnClickListener { action() }
        }
    }

    private fun openUrl(url: String) {
        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        } catch (e: Exception) {
            Toast.makeText(this, "Unable to open the link on this device.", Toast.LENGTH_LONG).show()
        }
    }

    private fun makeText(value: String, size: Float, color: Int, bold: Boolean): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) typeface = Typeface.DEFAULT_BOLD
        }
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
