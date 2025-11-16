package modelo;

public class Pessoa {
    private int numero;
    private String nome;
    private String sexo;   // M ou F
    private int idade;

    public static int kp = 0; // contador global

    public Pessoa() {
        kp++;
    }

    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    @Override
    public String toString() {
        return "Número: " + numero +
               "\nNome: " + nome +
               "\nSexo: " + sexo +
               "\nIdade: " + idade +
               "\nKP: " + kp;
    }
}
