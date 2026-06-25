package br.sp.etec.sebrae

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Calendar

class AutorizacaoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_autorizacao)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Toolbar
        val toolbar = findViewById<Toolbar>(R.id.toolbarAutorizacao)
        setSupportActionBar(toolbar)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        // Campos
        val editNome = findViewById<EditText>(R.id.editNome)
        val editDocumento = findViewById<EditText>(R.id.editDocumento)
        val editApartamento = findViewById<EditText>(R.id.editApartamento)
        val editData = findViewById<EditText>(R.id.editData)

        val btnSalvar = findViewById<Button>(R.id.btnSalvar)

        // Calendário
        editData.setOnClickListener {

            val calendario = Calendar.getInstance()

            val ano = calendario.get(Calendar.YEAR)
            val mes = calendario.get(Calendar.MONTH)
            val dia = calendario.get(Calendar.DAY_OF_MONTH)

            val datePicker = DatePickerDialog(
                this,
                { _, year, month, dayOfMonth ->

                    val data =
                        String.format("%02d/%02d/%04d", dayOfMonth, month + 1, year)

                    editData.setText(data)

                },
                ano,
                mes,
                dia
            )

            datePicker.show()
        }

        // Botão salvar
        btnSalvar.setOnClickListener {

            if (editNome.text.toString().trim().isEmpty()) {
                editNome.error = "Informe o nome completo"
                editNome.requestFocus()
                return@setOnClickListener
            }

            if (editDocumento.text.toString().trim().isEmpty()) {
                editDocumento.error = "Informe o documento"
                editDocumento.requestFocus()
                return@setOnClickListener
            }

            if (editApartamento.text.toString().trim().isEmpty()) {
                editApartamento.error = "Informe o apartamento"
                editApartamento.requestFocus()
                return@setOnClickListener
            }

            if (editData.text.toString().trim().isEmpty()) {
                editData.error = "Selecione uma data"
                editData.requestFocus()
                return@setOnClickListener
            }

            Toast.makeText(
                this,
                "Autorização realizada com sucesso!",
                Toast.LENGTH_SHORT
            ).show()

            editNome.text.clear()
            editDocumento.text.clear()
            editApartamento.text.clear()
            editData.text.clear()

        }

    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        return when (item.itemId) {

            android.R.id.home -> {
                finish()
                true
            }

            else -> super.onOptionsItemSelected(item)

        }

    }
}