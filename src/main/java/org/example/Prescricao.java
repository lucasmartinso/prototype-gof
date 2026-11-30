package org.example;

public class Prescricao implements Cloneable {
    private int codigo;
    private String paciente;
    private Medicamento medicamento;
    private String posologia;

    public Prescricao(int codigo, String paciente, Medicamento medicamento, String posologia) {
        this.codigo = codigo;
        this.paciente = paciente;
        this.medicamento = medicamento;
        this.posologia = posologia;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getPaciente() {
        return paciente;
    }

    public void setPaciente(String paciente) {
        this.paciente = paciente;
    }

    public Medicamento getMedicamento() {
        return medicamento;
    }

    public void setMedicamento(Medicamento medicamento) {
        this.medicamento = medicamento;
    }

    public String getPosologia() {
        return posologia;
    }

    public void setPosologia(String posologia) {
        this.posologia = posologia;
    }

    @Override
    public Prescricao clone() throws CloneNotSupportedException {
        Prescricao prescricaoClone = (Prescricao) super.clone();
        prescricaoClone.medicamento = (Medicamento) prescricaoClone.medicamento.clone();
        return prescricaoClone;
    }

    @Override
    public String toString() {
        return "Prescricao{" +
                "codigo=" + codigo +
                ", paciente='" + paciente + '\'' +
                ", medicamento=" + medicamento +
                ", posologia='" + posologia + '\'' +
                '}';
    }
}