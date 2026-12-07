import { useEffect, useState } from 'react'
import { api } from '../api'

const ABAS = [
  { id: 'periodo', nome: 'Período' },
  { id: 'cursos', nome: 'Cursos' },
  { id: 'disciplinas', nome: 'Disciplinas' },
  { id: 'alunos', nome: 'Alunos' },
  { id: 'professores', nome: 'Professores' },
  { id: 'cobrancas', nome: 'Cobranças' },
]

function PainelSecretaria() {
  const [aba, setAba] = useState('periodo')

  return (
    <div>
      <div className="abas">
        {ABAS.map((a) => (
          <button key={a.id} className={aba === a.id ? 'ativa' : ''} onClick={() => setAba(a.id)}>
            {a.nome}
          </button>
        ))}
      </div>

      {aba === 'periodo' && <Periodo />}
      {aba === 'cursos' && <Cursos />}
      {aba === 'disciplinas' && <Disciplinas />}
      {aba === 'alunos' && <Alunos />}
      {aba === 'professores' && <Professores />}
      {aba === 'cobrancas' && <Cobrancas />}
    </div>
  )
}

function Mensagem({ msg }) {
  if (!msg) return null
  return <div className={'msg ' + msg.tipo}>{msg.texto}</div>
}

function nomeDe(lista, id) {
  const item = lista.find((x) => x.id === id)
  return item ? item.nome : '-'
}

function Periodo() {
  const [periodo, setPeriodo] = useState(null)
  const [disciplinas, setDisciplinas] = useState([])
  const [semestre, setSemestre] = useState('')
  const [msg, setMsg] = useState(null)

  function carregar() {
    api('GET', '/periodo').then(setPeriodo)
    api('GET', '/disciplinas').then(setDisciplinas)
  }

  useEffect(carregar, [])

  async function abrir() {
    try {
      await api('POST', '/periodo/abrir', { semestre })
      setMsg({ tipo: 'ok', texto: 'Período ' + semestre + ' aberto!' })
      setSemestre('')
      carregar()
    } catch (err) {
      setMsg({ tipo: 'erro', texto: err.message })
    }
  }

  async function encerrar() {
    try {
      await api('POST', '/periodo/encerrar')
      setMsg({ tipo: 'ok', texto: 'Período encerrado. Disciplinas com menos de 3 alunos foram canceladas.' })
      carregar()
    } catch (err) {
      setMsg({ tipo: 'erro', texto: err.message })
    }
  }

  const ativas = disciplinas.filter((d) => d.status === 'ATIVA').length
  const canceladas = disciplinas.filter((d) => d.status === 'CANCELADA').length
  const inscricoes = disciplinas.reduce((soma, d) => soma + d.inscritos, 0)

  return (
    <div>
      <div className="resumo">
        <div className="item">
          <div className="rotulo">Semestre atual</div>
          <div className="valor">{periodo ? periodo.semestre : '-'}</div>
        </div>
        <div className="item">
          <div className="rotulo">Situação</div>
          <div className="valor">
            {periodo && periodo.aberto ? (
              <span className="etiqueta ABERTO">ABERTO</span>
            ) : (
              <span className="etiqueta FECHADO">FECHADO</span>
            )}
          </div>
        </div>
        <div className="item">
          <div className="rotulo">Inscrições no semestre</div>
          <div className="valor">{inscricoes}</div>
        </div>
        <div className="item">
          <div className="rotulo">Disciplinas ativas / canceladas</div>
          <div className="valor">{ativas} / {canceladas}</div>
        </div>
      </div>

      <div className="caixa">
        <h3>Controle do período de matrículas</h3>
        {periodo && (
          <p>
            Início: {periodo.inicio} {periodo.fim && ' — Fim: ' + periodo.fim}
          </p>
        )}
        {periodo && periodo.aberto ? (
          <>
            <p className="vazio">
              Ao encerrar, disciplinas com pelo menos 3 alunos ficam ATIVAS e as outras são CANCELADAS.
            </p>
            <button className="perigo" onClick={encerrar}>Encerrar período {periodo.semestre}</button>
          </>
        ) : (
          <div className="form-linha">
            <input placeholder="Semestre (ex: 2027/2)" value={semestre} onChange={(e) => setSemestre(e.target.value)} />
            <button onClick={abrir}>Abrir novo período</button>
          </div>
        )}
        <Mensagem msg={msg} />
      </div>
    </div>
  )
}

function Cursos() {
  const [cursos, setCursos] = useState([])
  const [disciplinas, setDisciplinas] = useState([])
  const [nome, setNome] = useState('')
  const [creditos, setCreditos] = useState('')

  function carregar() {
    api('GET', '/cursos').then(setCursos)
    api('GET', '/disciplinas').then(setDisciplinas)
  }

  useEffect(carregar, [])

  async function salvar() {
    await api('POST', '/cursos', { nome, creditos: Number(creditos) })
    setNome('')
    setCreditos('')
    carregar()
  }

  async function remover(id) {
    await api('DELETE', '/cursos/' + id)
    carregar()
  }

  return (
    <div className="caixa">
      <h3>Cursos</h3>
      <div className="form-linha">
        <input placeholder="Nome do curso" value={nome} onChange={(e) => setNome(e.target.value)} />
        <input placeholder="Créditos" type="number" value={creditos} onChange={(e) => setCreditos(e.target.value)} />
        <button onClick={salvar} disabled={!nome}>Adicionar curso</button>
      </div>
      <table>
        <thead>
          <tr>
            <th>Nome</th>
            <th>Créditos</th>
            <th>Disciplinas</th>
            <th></th>
          </tr>
        </thead>
        <tbody>
          {cursos.map((c) => (
            <tr key={c.id}>
              <td>{c.nome}</td>
              <td>{c.creditos}</td>
              <td>{disciplinas.filter((d) => d.cursoId === c.id).length}</td>
              <td>
                <button className="perigo pequeno" onClick={() => remover(c.id)}>Excluir</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}

function Disciplinas() {
  const [disciplinas, setDisciplinas] = useState([])
  const [cursos, setCursos] = useState([])
  const [professores, setProfessores] = useState([])
  const [filtroCurso, setFiltroCurso] = useState('')
  const [form, setForm] = useState({ nome: '', creditos: '', valor: '', cursoId: '', professorId: '' })

  function carregar() {
    api('GET', '/disciplinas').then(setDisciplinas)
    api('GET', '/cursos').then(setCursos)
    api('GET', '/usuarios?tipo=PROFESSOR').then(setProfessores)
  }

  useEffect(carregar, [])

  function mudar(campo, valor) {
    setForm({ ...form, [campo]: valor })
  }

  async function salvar() {
    await api('POST', '/disciplinas', {
      ...form,
      creditos: Number(form.creditos),
      valor: Number(form.valor),
    })
    setForm({ nome: '', creditos: '', valor: '', cursoId: '', professorId: '' })
    carregar()
  }

  async function remover(id) {
    await api('DELETE', '/disciplinas/' + id)
    carregar()
  }

  const lista = filtroCurso ? disciplinas.filter((d) => d.cursoId === filtroCurso) : disciplinas

  return (
    <div className="caixa">
      <h3>Disciplinas</h3>
      <div className="form-linha">
        <input placeholder="Nome" value={form.nome} onChange={(e) => mudar('nome', e.target.value)} />
        <input placeholder="Créditos" type="number" style={{ width: 100 }} value={form.creditos} onChange={(e) => mudar('creditos', e.target.value)} />
        <input placeholder="Valor (R$)" type="number" style={{ width: 110 }} value={form.valor} onChange={(e) => mudar('valor', e.target.value)} />
        <select value={form.cursoId} onChange={(e) => mudar('cursoId', e.target.value)}>
          <option value="">Curso...</option>
          {cursos.map((c) => (
            <option key={c.id} value={c.id}>{c.nome}</option>
          ))}
        </select>
        <select value={form.professorId} onChange={(e) => mudar('professorId', e.target.value)}>
          <option value="">Professor...</option>
          {professores.map((p) => (
            <option key={p.id} value={p.id}>{p.nome}</option>
          ))}
        </select>
        <button onClick={salvar} disabled={!form.nome || !form.cursoId}>Adicionar</button>
      </div>

      <div className="form-linha">
        <span style={{ alignSelf: 'center' }}>Filtrar por curso:</span>
        <select value={filtroCurso} onChange={(e) => setFiltroCurso(e.target.value)}>
          <option value="">Todos</option>
          {cursos.map((c) => (
            <option key={c.id} value={c.id}>{c.nome}</option>
          ))}
        </select>
      </div>

      <table>
        <thead>
          <tr>
            <th>Nome</th>
            <th>Curso</th>
            <th>Professor</th>
            <th>Créd.</th>
            <th>Valor</th>
            <th>Inscritos</th>
            <th>Situação</th>
            <th></th>
          </tr>
        </thead>
        <tbody>
          {lista.map((d) => (
            <tr key={d.id}>
              <td>{d.nome}</td>
              <td>{nomeDe(cursos, d.cursoId)}</td>
              <td>{nomeDe(professores, d.professorId)}</td>
              <td>{d.creditos}</td>
              <td>R$ {d.valor.toFixed(2)}</td>
              <td>{d.inscritos} / 60</td>
              <td><span className={'etiqueta ' + d.status}>{d.status}</span></td>
              <td>
                <button className="perigo pequeno" onClick={() => remover(d.id)}>Excluir</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}

function Alunos() {
  const [alunos, setAlunos] = useState([])
  const [cursos, setCursos] = useState([])
  const [form, setForm] = useState({ nome: '', matricula: '', login: '', senha: '', cursoId: '' })
  const [msg, setMsg] = useState(null)

  function carregar() {
    api('GET', '/usuarios?tipo=ALUNO').then(setAlunos)
    api('GET', '/cursos').then(setCursos)
  }

  useEffect(carregar, [])

  function mudar(campo, valor) {
    setForm({ ...form, [campo]: valor })
  }

  async function salvar() {
    try {
      await api('POST', '/alunos', form)
      setForm({ nome: '', matricula: '', login: '', senha: '', cursoId: '' })
      setMsg({ tipo: 'ok', texto: 'Aluno cadastrado!' })
      carregar()
    } catch (err) {
      setMsg({ tipo: 'erro', texto: err.message })
    }
  }

  async function remover(id) {
    await api('DELETE', '/usuarios/' + id)
    carregar()
  }

  return (
    <div className="caixa">
      <h3>Alunos ({alunos.length})</h3>
      <div className="form-linha">
        <input placeholder="Nome completo" value={form.nome} onChange={(e) => mudar('nome', e.target.value)} />
        <input placeholder="Matrícula" style={{ width: 110 }} value={form.matricula} onChange={(e) => mudar('matricula', e.target.value)} />
        <input placeholder="Login" value={form.login} onChange={(e) => mudar('login', e.target.value)} />
        <input placeholder="Senha" type="password" style={{ width: 110 }} value={form.senha} onChange={(e) => mudar('senha', e.target.value)} />
        <select value={form.cursoId} onChange={(e) => mudar('cursoId', e.target.value)}>
          <option value="">Curso...</option>
          {cursos.map((c) => (
            <option key={c.id} value={c.id}>{c.nome}</option>
          ))}
        </select>
        <button onClick={salvar}>Adicionar</button>
      </div>
      <Mensagem msg={msg} />

      <table>
        <thead>
          <tr>
            <th>Matrícula</th>
            <th>Nome</th>
            <th>Curso</th>
            <th>Login</th>
            <th></th>
          </tr>
        </thead>
        <tbody>
          {alunos.map((a) => (
            <tr key={a.id}>
              <td>{a.matricula}</td>
              <td>{a.nome}</td>
              <td>{nomeDe(cursos, a.cursoId)}</td>
              <td>{a.login}</td>
              <td>
                <button className="perigo pequeno" onClick={() => remover(a.id)}>Excluir</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}

function Professores() {
  const [professores, setProfessores] = useState([])
  const [disciplinas, setDisciplinas] = useState([])
  const [form, setForm] = useState({ nome: '', login: '', senha: '' })
  const [msg, setMsg] = useState(null)

  function carregar() {
    api('GET', '/usuarios?tipo=PROFESSOR').then(setProfessores)
    api('GET', '/disciplinas').then(setDisciplinas)
  }

  useEffect(carregar, [])

  function mudar(campo, valor) {
    setForm({ ...form, [campo]: valor })
  }

  async function salvar() {
    try {
      await api('POST', '/professores', form)
      setForm({ nome: '', login: '', senha: '' })
      setMsg({ tipo: 'ok', texto: 'Professor cadastrado!' })
      carregar()
    } catch (err) {
      setMsg({ tipo: 'erro', texto: err.message })
    }
  }

  async function remover(id) {
    await api('DELETE', '/usuarios/' + id)
    carregar()
  }

  return (
    <div className="caixa">
      <h3>Professores ({professores.length})</h3>
      <div className="form-linha">
        <input placeholder="Nome completo" value={form.nome} onChange={(e) => mudar('nome', e.target.value)} />
        <input placeholder="Login" value={form.login} onChange={(e) => mudar('login', e.target.value)} />
        <input placeholder="Senha" type="password" value={form.senha} onChange={(e) => mudar('senha', e.target.value)} />
        <button onClick={salvar}>Adicionar</button>
      </div>
      <Mensagem msg={msg} />

      <table>
        <thead>
          <tr>
            <th>Nome</th>
            <th>Login</th>
            <th>Disciplinas</th>
            <th></th>
          </tr>
        </thead>
        <tbody>
          {professores.map((p) => (
            <tr key={p.id}>
              <td>{p.nome}</td>
              <td>{p.login}</td>
              <td>{disciplinas.filter((d) => d.professorId === p.id).length}</td>
              <td>
                <button className="perigo pequeno" onClick={() => remover(p.id)}>Excluir</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}

function Cobrancas() {
  const [cobrancas, setCobrancas] = useState([])
  const [alunos, setAlunos] = useState([])

  useEffect(() => {
    api('GET', '/cobrancas').then(setCobrancas)
    api('GET', '/usuarios?tipo=ALUNO').then(setAlunos)
  }, [])

  const total = cobrancas.reduce((soma, c) => soma + c.valorTotal, 0)

  return (
    <div className="caixa">
      <h3>Cobranças</h3>
      <p className="vazio">
        Enviadas automaticamente pelo sistema de matrículas. Total: <b>R$ {total.toFixed(2)}</b>
      </p>
      <table>
        <thead>
          <tr>
            <th>Aluno</th>
            <th>Semestre</th>
            <th>Valor</th>
            <th>Última atualização</th>
          </tr>
        </thead>
        <tbody>
          {cobrancas.map((c) => (
            <tr key={c.id}>
              <td>{nomeDe(alunos, c.alunoId)}</td>
              <td>{c.semestre}</td>
              <td>R$ {c.valorTotal.toFixed(2)}</td>
              <td>{c.atualizadaEm ? new Date(c.atualizadaEm).toLocaleString('pt-BR') : '-'}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}

export default PainelSecretaria
