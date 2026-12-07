package br.pucminas.matriculas.config;

import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.model.Curso;
import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.Professor;
import br.pucminas.matriculas.model.Secretaria;
import br.pucminas.matriculas.model.TipoMatricula;
import br.pucminas.matriculas.model.Usuario;
import br.pucminas.matriculas.repository.CursoRepository;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import br.pucminas.matriculas.service.MatriculaService;
import br.pucminas.matriculas.service.PeriodoService;
import br.pucminas.matriculas.service.UsuarioService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

// Popula o banco com dados de exemplo na primeira vez que o sistema roda
@Component
public class DadosIniciais implements CommandLineRunner {

    private final UsuarioService usuarioService;
    private final CursoRepository cursoRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final PeriodoService periodoService;
    private final MatriculaService matriculaService;

    public DadosIniciais(UsuarioService usuarioService, CursoRepository cursoRepository,
            DisciplinaRepository disciplinaRepository, PeriodoService periodoService,
            MatriculaService matriculaService) {
        this.usuarioService = usuarioService;
        this.cursoRepository = cursoRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.periodoService = periodoService;
        this.matriculaService = matriculaService;
    }

    @Override
    public void run(String... args) {
        if (usuarioService.existeAlgum()) {
            return;
        }

        usuarioService.criar(new Secretaria("Secretaria Acadêmica", "admin", "admin"));

        List<Usuario> professores = new ArrayList<>();
        String[][] dadosProfessores = {
            {"Carlos Eduardo Mendes", "carlos.mendes"},
            {"Fernanda Ribeiro Costa", "fernanda.costa"},
            {"Ricardo Almeida Souza", "ricardo.souza"},
            {"Juliana Martins Pereira", "juliana.pereira"},
            {"Marcos Vinícius Lopes", "marcos.lopes"},
            {"Patrícia Gomes Ferreira", "patricia.ferreira"},
            {"Rodrigo Teixeira Nunes", "rodrigo.nunes"},
            {"Aline Cardoso Barbosa", "aline.barbosa"},
        };
        for (String[] p : dadosProfessores) {
            professores.add(usuarioService.criar(new Professor(p[0], p[1], "123")));
        }

        Curso engSoft = cursoRepository.save(new Curso("Engenharia de Software", 240));
        Curso cienciaComp = cursoRepository.save(new Curso("Ciência da Computação", 260));
        Curso sistInfo = cursoRepository.save(new Curso("Sistemas de Informação", 220));
        Curso ads = cursoRepository.save(new Curso("Análise e Desenvolvimento de Sistemas", 160));

        criarDisciplinas(engSoft, professores, new String[] {
            "Algoritmos e Estruturas de Dados II", "Programação Orientada a Objetos",
            "Desenvolvimento de Interfaces Web", "Banco de Dados", "Engenharia de Requisitos",
            "Cálculo II", "Arquitetura de Computadores", "Teste de Software"
        });
        criarDisciplinas(cienciaComp, professores, new String[] {
            "Teoria dos Grafos", "Compiladores", "Inteligência Artificial", "Redes de Computadores",
            "Teoria da Computação", "Álgebra Linear", "Computação Gráfica"
        });
        criarDisciplinas(sistInfo, professores, new String[] {
            "Gestão de Projetos", "Sistemas Operacionais", "Segurança da Informação",
            "Empreendedorismo", "Modelagem de Processos de Negócio", "Estatística"
        });
        criarDisciplinas(ads, professores, new String[] {
            "Lógica de Programação", "Desenvolvimento Mobile", "Cloud Computing",
            "Programação para Web", "Libras"
        });

        List<Aluno> alunos = new ArrayList<>();
        alunos.add(aluno("Lucas Oliveira Santos", "lucas.santos", "2025001", engSoft));
        alunos.add(aluno("Mariana Rocha Lima", "mariana.lima", "2025002", engSoft));
        alunos.add(aluno("Gabriel Henrique Dias", "gabriel.dias", "2025003", engSoft));
        alunos.add(aluno("Beatriz Carvalho Moura", "beatriz.moura", "2025004", engSoft));
        alunos.add(aluno("Pedro Augusto Ramos", "pedro.ramos", "2025005", engSoft));
        alunos.add(aluno("Larissa Fernandes Alves", "larissa.alves", "2025006", engSoft));
        alunos.add(aluno("Thiago Batista Correia", "thiago.correia", "2025007", engSoft));
        alunos.add(aluno("Camila Duarte Freitas", "camila.freitas", "2025008", cienciaComp));
        alunos.add(aluno("Rafael Moreira Pinto", "rafael.pinto", "2025009", cienciaComp));
        alunos.add(aluno("Isabela Vieira Campos", "isabela.campos", "2025010", cienciaComp));
        alunos.add(aluno("Felipe Araújo Castro", "felipe.castro", "2025011", cienciaComp));
        alunos.add(aluno("Amanda Soares Monteiro", "amanda.monteiro", "2025012", cienciaComp));
        alunos.add(aluno("Vinícius Pires Cunha", "vinicius.cunha", "2025013", sistInfo));
        alunos.add(aluno("Letícia Andrade Rezende", "leticia.rezende", "2025014", sistInfo));
        alunos.add(aluno("Bruno Henrique Silva", "bruno.silva", "2025015", sistInfo));
        alunos.add(aluno("Natália Borges Machado", "natalia.machado", "2025016", sistInfo));
        alunos.add(aluno("Diego Fonseca Prado", "diego.prado", "2025017", ads));
        alunos.add(aluno("Carolina Neves Arantes", "carolina.arantes", "2025018", ads));
        alunos.add(aluno("Matheus Rangel Barros", "matheus.barros", "2025019", ads));
        // esse fica sem matricula, pra testar do zero
        Aluno semMatricula = aluno("Júlia Queiroz Tavares", "julia.tavares", "2025020", engSoft);

        periodoService.abrir("2027/1");

        // matricula cada aluno em algumas disciplinas do curso dele
        Random sorteio = new Random(42);
        for (Aluno a : alunos) {
            List<Disciplina> doCurso = new ArrayList<>(disciplinaRepository.findByCursoId(a.getCursoId()));
            Collections.shuffle(doCurso, sorteio);
            for (int i = 0; i < doCurso.size() && i < 5; i++) {
                TipoMatricula tipo = i < 4 ? TipoMatricula.OBRIGATORIA : TipoMatricula.OPTATIVA;
                matriculaService.matricular(a.getId(), doCurso.get(i).getId(), tipo);
            }
        }

        System.out.println(">> Dados de exemplo criados. Secretaria: admin/admin | demais usuários: senha 123");
        System.out.println(">> Aluno sem matrícula pra testar: " + semMatricula.getLogin());
    }

    private void criarDisciplinas(Curso curso, List<Usuario> professores, String[] nomes) {
        Random sorteio = new Random(curso.getNome().length());
        for (int i = 0; i < nomes.length; i++) {
            Disciplina d = new Disciplina();
            d.setNome(nomes[i]);
            d.setCreditos(i % 3 == 0 ? 2 : 4);
            d.setValor(d.getCreditos() == 4 ? 680.0 : 390.0);
            d.setCursoId(curso.getId());
            d.setProfessorId(professores.get(sorteio.nextInt(professores.size())).getId());
            disciplinaRepository.save(d);
        }
    }

    private Aluno aluno(String nome, String login, String matricula, Curso curso) {
        return (Aluno) usuarioService.criar(new Aluno(nome, login, "123", matricula, curso.getId()));
    }
}
