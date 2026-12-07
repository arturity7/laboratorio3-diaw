import { useState } from 'react'
import Login from './pages/Login'
import PainelAluno from './pages/PainelAluno'
import PainelProfessor from './pages/PainelProfessor'
import PainelSecretaria from './pages/PainelSecretaria'

const NOMES_TIPO = { ALUNO: 'Aluno', PROFESSOR: 'Professor', SECRETARIA: 'Secretaria' }

function App() {
  // guarda o usuario logado no localStorage pra nao perder no F5
  const [usuario, setUsuario] = useState(() => JSON.parse(localStorage.getItem('usuario')))

  function entrar(u) {
    localStorage.setItem('usuario', JSON.stringify(u))
    setUsuario(u)
  }

  function sair() {
    localStorage.removeItem('usuario')
    setUsuario(null)
  }

  if (!usuario) {
    return <Login onLogin={entrar} />
  }

  return (
    <div>
      <div className="topo">
        <span className="titulo">🎓 Sistema de Matrículas</span>
        <div className="usuario">
          <span>
            {usuario.nome} <small>({NOMES_TIPO[usuario.tipo]})</small>
          </span>
          <button className="secundario pequeno" onClick={sair}>Sair</button>
        </div>
      </div>
      <div className="conteudo">
        {usuario.tipo === 'ALUNO' && <PainelAluno aluno={usuario} />}
        {usuario.tipo === 'PROFESSOR' && <PainelProfessor professor={usuario} />}
        {usuario.tipo === 'SECRETARIA' && <PainelSecretaria />}
      </div>
    </div>
  )
}

export default App
