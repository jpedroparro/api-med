package med.voll.api.paciente;

public record DadosListagemPaciente(String id,String nome, String email, String cpf) {

    public DadosListagemPaciente(Paciente paciente){
        this(paciente.getId().toString(),paciente.getNome(),paciente.getEmail(),paciente.getCpf());
    }
}
