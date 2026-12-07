import { useState } from 'react'
import { api } from '../api'

function Login({ onLogin }) {
  const [login, setLogin] = useState('')
  const [senha, setSenha] = useState('')
  const [erro, setErro] = useState('')

  async function entrar(e) {
    e.preventDefault()
    try {
      const usuario = await api('POST', '/login', { login, senha })
      onLogin(usuario)
    } catch (err) {
      setErro(err.message)
    }
  }

  return (
    <div className="tela-login">
      <div className="caixa login">
        <h2>🎓 Sistema de Matrículas</h2>
        <p className="vazio">Entre com seu usuário e senha</p>
        <form onSubmit={entrar}>
          <label>Usuário</label>
          <input value={login} onChange={(e) => setLogin(e.target.value)} placeholder="ex: lucas.santos" />
          <label>Senha</label>
          <input type="password" value={senha} onChange={(e) => setSenha(e.target.value)} />
          <button type="submit">Entrar</button>
        </form>
        {erro && <div className="msg erro">{erro}</div>}
        <p className="dica">Secretaria: admin / admin — demais usuários: senha 123</p>
      </div>
    </div>
  )
}

export default Login
