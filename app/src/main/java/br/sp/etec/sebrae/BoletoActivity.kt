package br.sp.etec.sebrae

import android.os.Bundle
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.sp.etec.sebrae.adapter.BoletoAdapter
import br.sp.etec.sebrae.model.Boleto

class BoletoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_boleto)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val toolbarBoleto = findViewById<Toolbar>(R.id.toolbarBoleto)
        setSupportActionBar(toolbarBoleto)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val rc = findViewById<RecyclerView>(R.id.recyclerBoleto)
        rc.layoutManager = LinearLayoutManager(this)

        val boletos = listOf(
            Boleto(1, "Taxa Condominio Abril", 1000.0, "30/04/2026"),
        Boleto(2, "Taxa Condominio Maio", 1001.0, "30/05/2026"),
        Boleto(3, "Taxa Condominio Junho", 1002.0, "30/06/2026"),
        Boleto(4, "Taxa Condominio Julho", 1003.0, "30/07/2026"),
        Boleto(5, "Taxa Condominio Agosto", 1004.0, "30/08/2026"),
            Boleto(6, "Taxa Condominio Setembro", 1005.0, "30/09/2026"),
            Boleto(7, "Taxa Condominio Outubro", 1006.0, "30/10/2026"),
            Boleto(8, "Taxa Condominio Novembro", 1007.0, "30/11/2026"),
            Boleto(9, "Taxa Condominio Dezembro", 1008.0, "30/12/2026"),
        )

        rc.adapter = BoletoAdapter(boletos)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                finish() // Volta para a tela anterior
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}