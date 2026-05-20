package com.example.gerenciadorprojetos;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editNomeProjeto;
    private RadioGroup radioGroupFormato;
    private Spinner spinnerPlataforma;
    private CheckBox checkPrioridade;
    private Button btnLimpar, btnSalvar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        editNomeProjeto = findViewById(R.id.editNomeProjeto);
        radioGroupFormato = findViewById(R.id.radioGroupFormato);
        spinnerPlataforma = findViewById(R.id.spinnerPlataforma);
        checkPrioridade = findViewById(R.id.checkPrioridade);
        btnLimpar = findViewById(R.id.btnLimpar);
        btnSalvar = findViewById(R.id.btnSalvar);



        // adicionando itens no spiner
        String[] plataformas = {"Selecione...", "YouTube", "TikTok", "Instagram"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, plataformas);
        spinnerPlataforma.setAdapter(adapter);


        // btn limpar
        btnLimpar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editNomeProjeto.setText("");
                editNomeProjeto.setError(null); // tira o aviso de erro, se tiver
                radioGroupFormato.clearCheck();
                checkPrioridade.setChecked(false);
                spinnerPlataforma.setSelection(0);
                Toast.makeText(MainActivity.this, "Campos limpos!", Toast.LENGTH_SHORT).show();
            }
        });


        // btn salvar

        btnSalvar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nome = editNomeProjeto.getText().toString().trim();
                int idSelecionado = radioGroupFormato.getCheckedRadioButtonId();

                // 1. erro
                if (nome.isEmpty() || idSelecionado == -1) {
                    Toast.makeText(MainActivity.this, "erro: preencha o nome e o formato", Toast.LENGTH_LONG).show();

                    if (nome.isEmpty()) {

                        editNomeProjeto.setError("campo obrigatorio");
                        editNomeProjeto.requestFocus();
                    }
                }


                // 2. captura e exibicao
                else {


                    String formato = "";
                    if (idSelecionado == R.id.radioHorizontal) {
                        formato = "Horizontal";
                    } else if (idSelecionado == R.id.radioVertical) {
                        formato = "Vertical";
                    }

                    String plataforma = spinnerPlataforma.getSelectedItem().toString();
                    boolean prioridade = checkPrioridade.isChecked();
                    String statusPrioridade = prioridade ? "Sim" : "Nao";



                    // msg final
                    String mensagemFinal = "Nome: " + nome +
                            "\nFormato: " + formato +
                            "\nPlataforma: " + plataforma +
                            "\nPrioridade: " + statusPrioridade;

                    Toast.makeText(MainActivity.this, mensagemFinal, Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}