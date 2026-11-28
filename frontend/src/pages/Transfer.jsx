import { useState } from 'react'
import { useSearchParams } from 'react-router-dom'
import { transfer } from '../api/bankApi.js'
import Alert from '../components/Alert.jsx'
import { checkAccountNumber, checkAmount, getErrorMessage } from '../utils/format.js'

export default function Transfer() {
    const [params] = useSearchParams()
    const [fromAccount, setFromAccount] = useState(params.get('from') || '')
    const [toAccount, setToAccount] = useState('')
    const [amount, setAmount] = useState('')
    const [note, setNote] = useState('')
    const [loading, setLoading] = useState(false)
    const [error, setError] = useState('')
    const [success, setSuccess] = useState('')

    const onSubmit = async (e) => {
        e.preventDefault()
        setSuccess('')
        const problem =
            checkAccountNumber(fromAccount, 'Sender account') ||
            checkAccountNumber(toAccount, 'Receiver account') ||
            checkAmount(amount)
        if (problem) {
            setError(problem)
            return
        }
        if (fromAccount.trim() === toAccount.trim()) {
            setError('Cannot transfer to your own account')
            return
        }
        setError('')
        setLoading(true)
        try {
            const { data } = await transfer({
                fromAccount: fromAccount.trim(),
                toAccount: toAccount.trim(),
                amount: Number(amount),
                note: note.trim() || null,
            })
            setSuccess(`${data.message}: ${fromAccount.trim()} → ${toAccount.trim()}`)
            setAmount('')
            setNote('')
        } catch (err) {
            setError(getErrorMessage(err))
        } finally {
            setLoading(false)
        }
    }

    return (
        <section className="card narrow">
            <h1>Transfer</h1>
            <form onSubmit={onSubmit}>
                <label>
                    From account
                    <input value={fromAccount} onChange={(e) => setFromAccount(e.target.value.toUpperCase())} placeholder="AC000001" />
                </label>
                <label>
                    To account
                    <input value={toAccount} onChange={(e) => setToAccount(e.target.value.toUpperCase())} placeholder="AC000002" />
                </label>
                <label>
                    Amount (₹)
                    <input value={amount} onChange={(e) => setAmount(e.target.value)} inputMode="decimal" placeholder="0.00" />
                </label>
                <label>
                    Note (optional)
                    <input value={note} onChange={(e) => setNote(e.target.value)} maxLength={255} />
                </label>

                <Alert>{error}</Alert>
                <Alert type="success">{success}</Alert>

                <button type="submit" disabled={loading}>
                    {loading ? 'Transferring…' : 'Transfer'}
                </button>
            </form>
        </section>
    )
}