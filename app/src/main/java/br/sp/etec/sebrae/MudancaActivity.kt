package br.sp.etec.sebrae

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MudancaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_mudanca)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val toolbar = findViewById<Toolbar>(R.id.toolbarMudanca)
        setSupportActionBar(toolbar)

        supportActionBar?.title = "Mudança"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        toolbar.setNavigationOnClickListener {
            finish()
        }

        val editNome = findViewById<EditText>(R.id.editNome)
        val editApartamento = findViewById<EditText>(R.id.editApartamento)
        val editData = findViewById<EditText>(R.id.editData)
        val editTipo = findViewById<EditText>(R.id.editTipo)

        val btn = findViewById<Button>(R.id.btnCadastrarMudanca)

        btn.setOnClickListener {

            if (editNome.text.toString().trim().isEmpty()) {
                editNome.error = "Informe o nome do responsável"
                editNome.requestFocus()
                return@setOnClickListener
            }

            if (editApartamento.text.toString().trim().isEmpty()) {
                editApartamento.error = "Informe o número do apartamento"
                editApartamento.requestFocus()
                return@setOnClickListener
            }

            if (editData.text.toString().trim().isEmpty()) {
                editData.error = "Informe a data da mudança"
                editData.requestFocus()
                return@setOnClickListener
            }

            if (editTipo.text.toString().trim().isEmpty()) {
                editTipo.error = "Informe o tipo da mudança"
                editTipo.requestFocus()
                return@setOnClickListener
            }

            Toast.makeText(
                this,
                "Cadastro realizado com sucesso!",
                Toast.LENGTH_SHORT
            ).show()

            editNome.text.clear()
            editApartamento.text.clear()
            editData.text.clear()
            editTipo.text.clear()
        }
    }
}