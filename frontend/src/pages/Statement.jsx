import { useCallback, useEffect, useState } from 'react'
import { useNavigate, useParams } from 'react-router-dom'
import { getStatement } from '../api/bankApi.js'
import Alert from '../components/Alert.jsx'
import {
    TYPE_LABELS, checkAccountNumber, formatDateTime, formatMoney, getErrorMessage, isCredit,
} from '../utils/format.js'

export default function Statement() {
    const { accountNumber } = useParams()
    const navigate = useNavigate()
    const [input, setInput] = useState(accountNumber || '')
    const [rows, setRows] = useState(null)
    const [loading, setLoading] = useState(false)
    const [error, setError] = useState('')

    const load = useCallback(async (acc) => {
        setLoading(true)
        setError('')
        setRows(null)
        try {
            const { data } = await getStatement(acc)
            setRows(data)
        } catch (err) {
            setError(getErrorMessage(err))
        } finally {
            setLoading(false)
        }
    }, [])

    useEffect(() => {
        if (accountNumber) {
            setInput(accountNumber)
            load(accountNumber)
        } else {
            setRows(null)
            setError('')
        }
    }, [accountNumber, load])

    const onSubmit = (e) => {
        e.preventDefault()
        const acc = input.trim()
        const problem = checkAccountNumber(acc)
        if (problem) {
            setError(problem)
            return
        }
        navigate(`/statement/${acc}`)
    }

    return (
        <section>
            <h1>Account Statement</h1>

            <form className="toolbar" onSubmit={onSubmit}>
                <input value={input} onChange={(e) => setInput(e.target.value.toUpperCase())} placeholder="AC000001" />
                <button type="submit">View statement</button>
            </form>

            <Alert>{error}</Alert>
            {loading && <p className="muted">Loading…</p>}
            {rows && rows.length === 0 && <p className="muted">No transactions yet.</p>}

            {rows && rows.length > 0 && (
                <div className="table-wrap">
                    <table>
                        <thead>
                        <tr>
                            <th>Date</th>
                            <th>Type</th>
                            <th className="num">Amount</th>
                            <th className="num">Balance before</th>
                            <th className="num">Balance after</th>
                            <th>Note</th>
                        </tr>
                        </thead>
                        <tbody>
                        {rows.map((t) => (
                            <tr key={t.id}>
                                <td>{formatDateTime(t.timestamp)}</td>
                                <td>{TYPE_LABELS[t.type] || t.type}</td>
                                <td className={`num ${isCredit(t.type) ? 'credit' : 'debit'}`}>
                                    {isCredit(t.type) ? '+' : '−'}
                                    {formatMoney(t.amount)}
                                </td>
                                <td className="num">{formatMoney(t.balanceBefore)}</td>
                                <td className="num">{formatMoney(t.balanceAfter)}</td>
                                <td>{t.note || '—'}</td>
                            </tr>
                        ))}
                        </tbody>
                    </table>
                </div>
            )}
        </section>
    )
}