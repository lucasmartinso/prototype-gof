import org.example.Medicamento;
import org.example.Prescricao;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

public class PrescricaoTest {
    @Test
    void deveClonarPrescricao() throws CloneNotSupportedException {
        Prescricao prescricao = new Prescricao(1, "Paciente Original", new Medicamento("Losartana", 50), "1x ao dia");

        Prescricao prescricaoClone = prescricao.clone();
        prescricaoClone.setCodigo(2);
        prescricaoClone.setPaciente("Paciente Clonado");
        prescricaoClone.getMedicamento().setDosagem(100);

        assertEquals("Prescricao{codigo=1, paciente='Paciente Original', medicamento=Medicamento{nome='Losartana', dosagem=50}, posologia='1x ao dia'}", prescricao.toString());
        assertEquals("Prescricao{codigo=2, paciente='Paciente Clonado', medicamento=Medicamento{nome='Losartana', dosagem=100}, posologia='1x ao dia'}", prescricaoClone.toString());
    }

    @Test
    void deveClonarMedicamentoEmNovaInstancia() throws CloneNotSupportedException {
        Prescricao prescricao = new Prescricao(1, "Paciente", new Medicamento("Losartana", 50), "1x ao dia");

        Prescricao prescricaoClone = prescricao.clone();

        assertNotSame(prescricao.getMedicamento(), prescricaoClone.getMedicamento());
    }
}