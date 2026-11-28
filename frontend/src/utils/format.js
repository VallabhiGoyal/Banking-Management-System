export const ACCOUNT_RE = /^AC\d{6}$/

export const formatMoney = (value) =>
  new Intl.NumberFormat('en-IN', { style: 'currency', currency: 'INR' }).format(
    Number(value ?? 0),
  )

export function formatDateTime(value) {
  if (!value) return '—'
  // Spring may send an ISO string or an array [y, m, d, h, min, s]
  const d = Array.isArray(value)
    ? new Date(value[0], value[1] - 1, value[2], value[3] || 0, value[4] || 0, value[5] || 0)
    : new Date(value)
  return Number.isNaN(d.getTime())
    ? String(value)
    : d.toLocaleString('en-IN', { dateStyle: 'medium', timeStyle: 'short' })
}

export const TYPE_LABELS = {
  DEPOSIT: 'Deposit',
  WITHDRAW: 'Withdrawal',
  TRANSFER_IN: 'Transfer in',
  TRANSFER_OUT: 'Transfer out',
}

export const isCredit = (type) => type === 'DEPOSIT' || type === 'TRANSFER_IN'

export function getErrorMessage(err) {
  if (err.response?.data?.error) return err.response.data.error
  if (err.request) return 'Cannot reach the server. Is the backend running on port 8080?'
  return err.message || 'Something went wrong'
}

export function checkAmount(text) {
  const n = Number(text)
  if (text === '' || Number.isNaN(n) || n <= 0) return 'Enter an amount greater than 0'
  if (!/^\d+(\.\d{1,2})?$/.test(text.trim())) return 'Amount can have at most 2 decimal places'
  return ''
}

export function checkAccountNumber(text, label = 'Account number') {
  return ACCOUNT_RE.test(text.trim()) ? '' : `${label} must look like AC000001`
}
