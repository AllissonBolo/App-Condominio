package br.sp.etec.sebrae

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var btnBoleto = findViewById<Button>(R.id.btnBoleto)
        btnBoleto.setOnClickListener {
            var intent = Intent(this, BoletoActivity::class.java)
            startActivity(intent)
        }


        var btnReserva = findViewById<Button>(R.id.btnReserva)
        btnReserva.setOnClickListener {
            var intent = Intent(this, ReservaActivity::class.java)
            startActivity(intent)
        }

        val btnMural = findViewById<Button>(R.id.btnMural)

        btnMural.setOnClickListener {

            val intent = Intent(this, MuralActivity::class.java)
            startActivity(intent)

        }

        val btnContato = findViewById<Button>(R.id.btnContatos)

        btnContato.setOnClickListener {
            val intent = Intent(this, ContatoActivity::class.java)
            startActivity(intent)
        }

        val btnPrestacao = findViewById<Button>(R.id.btnPrestacao)

        btnPrestacao.setOnClickListener {

            val intent = Intent(this, PrestacaoActivity::class.java)
            startActivity(intent)

        }

        val btnMudanca = findViewById<Button>(R.id.btnMudanca)

        btnMudanca.setOnClickListener {

            val intent = Intent(this, MudancaActivity::class.java)
            startActivity(intent)

        }

        val btnAutorizacao = findViewById<Button>(R.id.btnAutorizacao)

        btnAutorizacao.setOnClickListener {

            val intent = Intent(this, AutorizacaoActivity::class.java)
            startActivity(intent)

        }
    }
}