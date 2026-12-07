const URL_API = 'http://localhost:8080/api'

// funcao generica pra chamar o back-end
export async function api(metodo, caminho, corpo) {
  const resposta = await fetch(URL_API + caminho, {
    method: metodo,
    headers: { 'Content-Type': 'application/json' },
    body: corpo ? JSON.stringify(corpo) : undefined,
  })

  if (!resposta.ok) {
    const erro = await resposta.json().catch(() => ({}))
    throw new Error(erro.message || 'Erro na requisição')
  }

  const texto = await resposta.text()
  return texto ? JSON.parse(texto) : null
}
