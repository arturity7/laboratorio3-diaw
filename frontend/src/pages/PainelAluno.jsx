import { useEffect, useState } from 'react'
import { api } from '../api'

function PainelAluno({ aluno }) {
  const [periodo, setPeriodo] = useState(null)
  const [cursos, setCursos] = useState([])
  const [disciplinas, setDisciplinas] = useState([])
  const [matriculas, setMatriculas] = useState([])
  const [cobrancas, setCobrancas] = useState([])
  const [msg, setMsg] = useState(null)

  async function carregar() {
    setPeriodo(await api('GET', '/periodo'))
    setCursos(await api('GET', '/cursos'))
    setDisciplinas(await api('GET', '/disciplinas'))
    setMatriculas(await api('GET', '/matriculas?alunoId=' + aluno.id))
    setCobrancas(await api('GET', '/cobrancas?alunoId=' + aluno.id))
  }

  useEffect(() => {
    carregar()
  }, [])

  async function matricular(disciplinaId, tipo) {
    try {
      await api('POST', '/matriculas', { alunoId: aluno.id, disciplinaId, tipo })
      setMsg({ tipo: 'ok', texto: 'Matrícula realizada!' })
      carregar()
    } catch (err) {
      setMsg({ tipo: 'erro', texto: err.message })
    }
  }

  async function cancelar(id) {
    try {
      await api('DELETE', '/matriculas/' + id)
      setMsg({ tipo: 'ok', texto: 'Matrícula cancelada.' })
      carregar()
    } catch (err) {
      setMsg({ tipo: 'erro', texto: err.message })
    }
  }

  const semestre = periodo ? periodo.semestre : null
  const curso = cursos.find((c) => c.id === aluno.cursoId)
  const doMeuCurso = disciplinas.filter((d) => d.cursoId === aluno.cursoId)
  const doSemestre = matriculas.filter((m) => m.semestre === semestre)
  const obrigatorias = doSemestre.filter((m) => m.tipo === 'OBRIGATORIA').length
  const optativas = doSemestre.filter((m) => m.tipo === 'OPTATIVA').length
  const cobranca = cobrancas.find((c) => c.semestre === semestre)

  function buscarDisciplina(id) {
    return disciplinas.find((d) => d.id === id) || { nome: '?' }
  }

  function jaMatriculado(disciplinaId) {
    return doSemestre.some((m) => m.disciplinaId === disciplinaId)
  }

  return (
    <div>
      <div className="resumo">
        <div className="item">
          <div className="rotulo">Curso</div>
          <div className="valor" style={{ fontSize: 15 }}>{curso ? curso.nome : '-'}</div>
        </div>
        <div className="item">
          <div className="rotulo">Período {semestre}</div>
          <div className="valor">
            {periodo && periodo.aberto ? (
              <span className="etiqueta ABERTO">ABERTO</span>
            ) : (
              <span className="etiqueta FECHADO">FECHADO</span>
            )}
          </div>
        </div>
        <div className="item">
          <div className="rotulo">Obrigatórias</div>
          <div className="valor">{obrigatorias} / 4</div>
        </div>
        <div className="item">
          <div className="rotulo">Optativas</div>
          <div className="valor">{optativas} / 2</div>
        </div>
        <div className="item">
          <div className="rotulo">Valor do semestre</div>
          <div className="valor">R$ {cobranca ? cobranca.valorTotal.toFixed(2) : '0.00'}</div>
        </div>
      </div>

      {msg && <div className={'msg ' + msg.tipo}>{msg.texto}</div>}

      <div className="caixa">
        <h3>Minhas matrículas ({semestre})</h3>
        {doSemestre.length === 0 ? (
          <p className="vazio">Você ainda não tem matrículas neste semestre.</p>
        ) : (
          <table>
            <thead>
              <tr>
                <th>Disciplina</th>
                <th>Tipo</th>
                <th>Créditos</th>
                <th>Situação</th>
                <th></th>
              </tr>
            </thead>
            <tbody>
              {doSemestre.map((m) => {
                const d = buscarDisciplina(m.disciplinaId)
                return (
                  <tr key={m.id}>
                    <td>{d.nome}</td>
                    <td><span className={'etiqueta ' + m.tipo}>{m.tipo}</span></td>
                    <td>{d.creditos}</td>
                    <td><span className={'etiqueta ' + d.status}>{d.status}</span></td>
                    <td>
                      <button className="perigo pequeno" onClick={() => cancelar(m.id)} disabled={!periodo?.aberto}>
                        Cancelar
                      </button>
                    </td>
                  </tr>
                )
              })}
            </tbody>
          </table>
        )}
      </div>

      <div className="caixa">
        <h3>Disciplinas do meu curso</h3>
        <p className="vazio">Até 4 obrigatórias (1ª opção) e 2 optativas por semestre. Máximo de 60 alunos por turma.</p>
        <table>
          <thead>
            <tr>
              <th>Disciplina</th>
              <th>Créditos</th>
              <th>Valor</th>
              <th>Vagas</th>
              <th></th>
            </tr>
          </thead>
          <tbody>
            {doMeuCurso.map((d) => (
              <tr key={d.id}>
                <td>{d.nome}</td>
                <td>{d.creditos}</td>
                <td>R$ {d.valor.toFixed(2)}</td>
                <td>{d.inscritos} / 60</td>
                <td>
                  {jaMatriculado(d.id) ? (
                    <span className="etiqueta ATIVA">Matriculado</span>
                  ) : (
                    <>
                      <button className="pequeno" onClick={() => matricular(d.id, 'OBRIGATORIA')}>
                        Obrigatória
                      </button>{' '}
                      <button className="secundario pequeno" onClick={() => matricular(d.id, 'OPTATIVA')}>
                        Optativa
                      </button>
                    </>
                  )}
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  )
}

export default PainelAluno
