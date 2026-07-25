package maquina_de_cafe_java;

public class Pedido {
    private String bebida;
    private float preco;
    private String acucar;
    private String personalizacao;

    // getters e setters
    public String getBebida() { return bebida; }
    public void setBebida(String bebida) { this.bebida = bebida; }

    public float getPreco() { return preco; }
    public void setPreco(float preco) { this.preco = preco; }

    public String getAcucar() { return acucar; }
    public void setAcucar(String acucar) { this.acucar = acucar; }

    public String getPersonalizacao() { return personalizacao; }
    public void setPersonalizacao(String personalizacao) { this.personalizacao = personalizacao; }
}
