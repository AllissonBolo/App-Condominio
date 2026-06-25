package br.sp.etec.sebrae

import android.os.Bundle
import android.view.MenuItem
import android.widget.Button
import android.widget.Toolbar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.sp.etec.sebrae.adapter.MuralAdapter
import br.sp.etec.sebrae.model.Mural

class MuralActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_mural)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val recycler = findViewById<RecyclerView>(R.id.recyclerMural)

        recycler.layoutManager = LinearLayoutManager(this)

        val lista = listOf(

            Mural(1, "Novo Bicicletário"),
            Mural(2, "Portão de Veículos"),
            Mural(3, "Alarme do Edifício"),
            Mural(4, "Festa Junina")

        )

        recycler.adapter = MuralAdapter(lista)

        val btnVoltar = findViewById<Button>(R.id.btnVoltar)

        btnVoltar.setOnClickListener {
            finish()
        }

    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        return when(item.itemId){

            android.R.id.home ->{
                finish()
                true
            }

            else -> super.onOptionsItemSelected(item)

        }

    }

}