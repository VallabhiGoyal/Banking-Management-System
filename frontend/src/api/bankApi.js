import axios from 'axios'

const api = axios.create({ baseURL: '/api' })

export const openAccount = (data) => api.post('/accounts', data)

export const listAccounts = (name) =>
  api.get('/accounts', { params: name ? { name } : {} })

export const deposit = (accountNumber, data) =>
  api.post(`/accounts/${accountNumber}/deposit`, data)

export const withdraw = (accountNumber, data) =>
  api.post(`/accounts/${accountNumber}/withdraw`, data)

export const transfer = (data) => api.post('/transfers', data)

export const getStatement = (accountNumber) =>
  api.get(`/accounts/${accountNumber}/statement`)
