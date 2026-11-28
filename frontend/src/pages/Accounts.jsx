import { useCallback, useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import { listAccounts } from '../api/bankApi.js'
import Alert from '../components/Alert.jsx'
import { formatMoney, getErrorMessage } from '../utils/format.js'

export default function Accounts() {
    const [accounts, setAccounts] = useState([])
    const [query, setQuery] = useState('')
    const [loading, setLoading] = useState(true)
    const [error, setError] = useState('')

    const load = useCallback(async (name = '') => {
        setLoading(true)
        setError('')
        try {
            const { data } = await listAccounts(name.trim())
            setAccounts(data)
        } catch (err) {
            setError(getErrorMessage(err))
        } finally {
            setLoading(false)
        }
    }, [])

    useEffect(() => {
        load()
    }, [load])

    const onSearch = (e) => {
        e.preventDefault()
        load(query)
    }

    const onClear = () => {
        setQuery('')
        load()
    }

    return (
        <section>
            <h1>Accounts</h1>

            <form className="toolbar" onSubmit={onSearch}>
                <input
                    type="text"
                    placeholder="Search by customer name"
                    value={query}
                    onChange={(e) => setQuery(e.target.value)}
                />
                <button type="submit">Search</button>
                {query && (
                    <button type="button" className="secondary" onClick={onClear}>
                        Clear
                    </button>
                )}
            </form>

            <Alert>{error}</Alert>
            {loading && <p className="muted">Loading…</p>}

            {!loading && !error && accounts.length === 0 && (
                <p className="muted">
                    No accounts found. <Link to="/open">Open one</Link>.
                </p>
            )}

            {accounts.length > 0 && (
                <div className="table-wrap">
                    <table>
                        <thead>
                        <tr>
                            <th>Account</th>
                            <th>Type</th>
                            <th className="num">Balance</th>
                            <th>Actions</th>
                        </tr>
                        </thead>
                        <tbody>
                        {accounts.map((a) => (
                            <tr key={a.accountNumber}>
                                <td>
                                    <Link to={`/statement/${a.accountNumber}`}>{a.accountNumber}</Link>
                                </td>
                                <td>
                                    <span className="badge">{a.accountType}</span>
                                </td>
                                <td className="num">{formatMoney(a.balance)}</td>
                                <td className="actions">
                                    <Link to={`/transact?account=${a.accountNumber}&mode=deposit`}>Deposit</Link>
                                    <Link to={`/transact?account=${a.accountNumber}&mode=withdraw`}>Withdraw</Link>
                                    <Link to={`/transfer?from=${a.accountNumber}`}>Transfer</Link>
                                </td>
                            </tr>
                        ))}
                        </tbody>
                    </table>
                </div>
            )}
        </section>
    )
}