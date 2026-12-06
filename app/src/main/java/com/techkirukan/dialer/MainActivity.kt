
package com.techkirukan.dialer

import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.techkirukan.dialer.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupKeypad()
        setupCallButton()
    }

    private fun setupKeypad() {
        val keys = mapOf(
            binding.key1 to "1",
            binding.key2 to "2",
            binding.key3 to "3",
            binding.key4 to "4",
            binding.key5 to "5",
            binding.key6 to "6",
            binding.key7 to "7",
            binding.key8 to "8",
            binding.key9 to "9",
            binding.key0 to "0",
            binding.keyStar to "*",
            binding.keyHash to "#"
        )

        keys.forEach { (button, value) ->
            button.setOnClickListener {
                val editText = binding.phoneNumber
                val position = editText.selectionStart
                    .coerceIn(0, editText.text.length)

                editText.text?.insert(position, value)
                editText.setSelection(position + value.length)
            }
        }

        binding.deleteButton.setOnClickListener {
            val editText = binding.phoneNumber
            val text = editText.text
            val position = editText.selectionStart

            if (text.isNotEmpty() && position > 0) {
                text.delete(position - 1, position)
            }
        }
    }

    private fun setupCallButton() {
        binding.callButton.setOnClickListener {
            val number = binding.phoneNumber.text.toString().trim()

            if (number.isEmpty()) {
                Toast.makeText(
                    this,
                    "Please enter a phone number",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val intent = Intent(
                Intent.ACTION_DIAL,
                Uri.parse("tel:${Uri.encode(number)}")
            )

            startActivity(intent)
        }
    }
}
