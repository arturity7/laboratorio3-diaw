import { useEffect, useState } from 'react'
import { api } from '../api'

function PainelProfessor({ professor }) {
  const [disciplinas, setDisciplinas] = useState([])
  const [cursos, setCursos] = useState([])
  const [selecionada, setSelecionada] = useState(null)
  const [alunos, setAlunos] = useState([])

  useEffect(() => {
    api('GET', '/disciplinas?professorId=' + professor.id).then(setDisciplinas)
    api('GET', '/cursos').then(setCursos)
  }, [professor.id])

  async function verAlunos(disciplina) {
    setSelecionada(disciplina)
    setAlunos(await api('GET', '/disciplinas/' + disciplina.id + '/alunos'))
  }

  function nomeCurso(id) {
    const c = cursos.find((c) => c.id === id)
    return c ? c.nome : '-'
  }

  return (
    <div>
      <div className="caixa">
        <h3>Minhas disciplinas</h3>
        {disciplinas.length === 0 ? (
          <p className="vazio">Você não tem disciplinas.</p>
        ) : (
          <table>
            <thead>
              <tr>
                <th>Disciplina</th>
                <th>Curso</th>
                <th>Inscritos</th>
                <th>Situação</th>
                <th></th>
              </tr>
            </thead>
            <tbody>
              {disciplinas.map((d) => (
                <tr key={d.id}>
                  <td>{d.nome}</td>
                  <td>{nomeCurso(d.cursoId)}</td>
                  <td>{d.inscritos} / 60</td>
                  <td><span className={'etiqueta ' + d.status}>{d.status}</span></td>
                  <td>
                    <button className="pequeno" onClick={() => verAlunos(d)}>Ver alunos</button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        )}
      </div>

      {selecionada && (
        <div className="caixa">
          <h3>Alunos de {selecionada.nome}</h3>
          {alunos.length === 0 ? (
            <p className="vazio">Nenhum aluno matriculado.</p>
          ) : (
            <table>
              <thead>
                <tr>
                  <th>Matrícula</th>
                  <th>Nome</th>
                  <th>Login</th>
                </tr>
              </thead>
              <tbody>
                {alunos.map((a) => (
                  <tr key={a.id}>
                    <td>{a.matricula}</td>
                    <td>{a.nome}</td>
                    <td>{a.login}</td>
                  </tr>
                ))}
              </tbody>
            </table>
          )}
        </div>
      )}
    </div>
  )
}

export default PainelProfessor
