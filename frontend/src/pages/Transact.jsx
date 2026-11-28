import { useState } from 'react'
import { useSearchParams } from 'react-router-dom'
import { deposit, withdraw } from '../api/bankApi.js'
import Alert from '../components/Alert.jsx'
import { checkAccountNumber, checkAmount, getErrorMessage } from '../utils/format.js'

export default function Transact() {
    const [params] = useSearchParams()
    const [mode, setMode] = useState(params.get('mode') === 'withdraw' ? 'withdraw' : 'deposit')
    const [accountNumber, setAccountNumber] = useState(params.get('account') || '')
    const [amount, setAmount] = useState('')
    const [note, setNote] = useState('')
    const [loading, setLoading] = useState(false)
    const [error, setError] = useState('')
    const [success, setSuccess] = useState('')

    const onSubmit = async (e) => {
        e.preventDefault()
        setSuccess('')
        const problem = checkAccountNumber(accountNumber) || checkAmount(amount)
        if (problem) {
            setError(problem)
            return
        }
        setError('')
        setLoading(true)
        try {
            const call = mode === 'deposit' ? deposit : withdraw
            const { data } = await call(accountNumber.trim(), {
                amount: Number(amount),
                note: note.trim() || null,
            })
            setSuccess(`${data.message} (${accountNumber.trim()})`)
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
            <h1>Deposit / Withdraw</h1>

            <div className="segmented">
                <button type="button" className={mode === 'deposit' ? 'active' : ''} onClick={() => setMode('deposit')}>
                    Deposit
                </button>
                <button type="button" className={mode === 'withdraw' ? 'active' : ''} onClick={() => setMode('withdraw')}>
                    Withdraw
                </button>
            </div>

            <form onSubmit={onSubmit}>
                <label>
                    Account number
                    <input
                        value={accountNumber}
                        onChange={(e) => setAccountNumber(e.target.value.toUpperCase())}
                        placeholder="AC000001"
                    />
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
                    {loading ? 'Processing…' : mode === 'deposit' ? 'Deposit' : 'Withdraw'}
                </button>
            </form>
        </section>
    )
}