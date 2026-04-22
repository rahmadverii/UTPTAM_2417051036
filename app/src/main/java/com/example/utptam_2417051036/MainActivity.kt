package com.example.utptam_2417051036

import android.app.Activity
import android.os.Bundle
import android.widget.*
import android.view.Gravity
import android.graphics.Color

class MainActivity : Activity() {

    lateinit var mainLayout: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showMain()
    }

    private fun showMain() {

        val parent = LinearLayout(this)
        parent.orientation = LinearLayout.VERTICAL
        parent.setBackgroundColor(Color.parseColor("#EDE3C7"))

        val header = TextView(this)
        header.text = "Pet Care Reminder"
        header.textSize = 20f
        header.setTextColor(Color.BLACK)
        header.gravity = Gravity.CENTER
        header.setPadding(0, 40, 0, 40)
        header.setBackgroundColor(Color.parseColor("#D6CCE3"))

        mainLayout = LinearLayout(this)
        mainLayout.orientation = LinearLayout.VERTICAL
        mainLayout.setPadding(20, 20, 20, 20)

        addItem("Feed Pet", R.drawable.feed)
        addItem("Walk Pet", R.drawable.walk)
        addItem("Bath Pet", R.drawable.bath)
        addItem("Vaccination", R.drawable.vaccine)

        val scroll = ScrollView(this)
        scroll.addView(mainLayout)

        parent.addView(header)
        parent.addView(scroll)

        setContentView(parent)
    }

    private fun addItem(title: String, imageRes: Int) {

        val card = LinearLayout(this)
        card.orientation = LinearLayout.HORIZONTAL
        card.setPadding(25, 25, 25, 25)
        card.setBackgroundColor(Color.parseColor("#FFFFFF"))

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            200
        )
        params.setMargins(0, 0, 0, 20)
        card.layoutParams = params

        val image = ImageView(this)
        image.setImageResource(imageRes)
        image.layoutParams = LinearLayout.LayoutParams(150, 150)

        val text = TextView(this)
        text.text = title
        text.textSize = 18f
        text.setPadding(20, 0, 0, 0)
        text.layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)

        val checkBox = CheckBox(this)

        card.gravity = Gravity.CENTER_VERTICAL

        card.addView(image)
        card.addView(text)
        card.addView(checkBox)

        card.setOnClickListener {
            showDetail(title, imageRes)
        }

        mainLayout.addView(card)
    }

    private fun showDetail(title: String, imageRes: Int) {

        val parent = LinearLayout(this)
        parent.orientation = LinearLayout.VERTICAL
        parent.setPadding(30, 30, 30, 30)
        parent.setBackgroundColor(Color.parseColor("#EDE3C7"))

        val back = TextView(this)
        back.text = "← Back"
        back.textSize = 16f
        back.setOnClickListener {
            showMain()
        }

        val image = ImageView(this)
        image.setImageResource(imageRes)
        image.layoutParams = LinearLayout.LayoutParams(300, 300)

        val titleText = TextView(this)
        titleText.text = title
        titleText.textSize = 22f
        titleText.setPadding(0, 20, 0, 10)

        val status = TextView(this)
        status.text = "Status: Not Done"
        status.setBackgroundColor(Color.parseColor("#F8D7DA"))
        status.setPadding(20, 10, 20, 10)

        val desc = TextView(this)
        desc.text = "It's time to take care of your pet properly. Make sure everything is done well."
        desc.setPadding(0, 20, 0, 20)

        val button = Button(this)
        button.text = "Mark as Done"

        button.setOnClickListener {
            status.text = "Status: Done"
            Toast.makeText(this, "Task Completed", Toast.LENGTH_SHORT).show()
        }

        parent.gravity = Gravity.CENTER_HORIZONTAL

        parent.addView(back)
        parent.addView(image)
        parent.addView(titleText)
        parent.addView(status)
        parent.addView(desc)
        parent.addView(button)

        setContentView(parent)
    }
}