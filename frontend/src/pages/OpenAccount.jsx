import { useState } from 'react'
import { Link } from 'react-router-dom'
import { openAccount } from '../api/bankApi.js'
import Alert from '../components/Alert.jsx'
import { getErrorMessage } from '../utils/format.js'

export default function OpenAccount() {
    const [form, setForm] = useState({ customerName: '', email: '', accountType: 'SAVINGS' })
    const [loading, setLoading] = useState(false)
    const [error, setError] = useState('')
    const [created, setCreated] = useState('')

    const update = (e) => setForm({ ...form, [e.target.name]: e.target.value })

    const onSubmit = async (e) => {
        e.preventDefault()
        setError('')
        setCreated('')
        setLoading(true)
        try {
            const { data } = await openAccount({
                customerName: form.customerName.trim(),
                email: form.email.trim(),
                accountType: form.accountType,
            })
            setCreated(data.accountNumber)
            setForm({ customerName: '', email: '', accountType: 'SAVINGS' })
        } catch (err) {
            setError(getErrorMessage(err))
        } finally {
            setLoading(false)
        }
    }

    return (
        <section className="card narrow">
            <h1>Open Account</h1>
            <form onSubmit={onSubmit}>
                <label>
                    Customer name
                    <input name="customerName" value={form.customerName} onChange={update} required />
                </label>
                <label>
                    Email
                    <input name="email" type="email" value={form.email} onChange={update} required />
                </label>
                <label>
                    Account type
                    <select name="accountType" value={form.accountType} onChange={update}>
                        <option value="SAVINGS">Savings</option>
                        <option value="CURRENT">Current</option>
                    </select>
                </label>

                <Alert>{error}</Alert>
                {created && (
                    <Alert type="success">
                        Account opened: <strong>{created}</strong>.{' '}
                        <Link to={`/transact?account=${created}&mode=deposit`}>Make a first deposit</Link>
                    </Alert>
                )}

                <button type="submit" disabled={loading}>
                    {loading ? 'Opening…' : 'Open account'}
                </button>
            </form>
        </section>
    )
}