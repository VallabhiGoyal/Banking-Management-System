import { NavLink, Route, Routes } from 'react-router-dom'
import Accounts from './pages/Accounts.jsx'
import OpenAccount from './pages/OpenAccount.jsx'
import Transact from './pages/Transact.jsx'
import Transfer from './pages/Transfer.jsx'
import Statement from './pages/Statement.jsx'

const links = [
  { to: '/', label: 'Accounts', end: true },
  { to: '/open', label: 'Open Account' },
  { to: '/transact', label: 'Deposit / Withdraw' },
  { to: '/transfer', label: 'Transfer' },
  { to: '/statement', label: 'Statement' },
]

export default function App() {
  return (
      <>
        <header className="topbar">
          <div className="container topbar-inner">
            <span className="brand">🏦 Bank</span>
            <nav>
              {links.map((l) => (
                  <NavLink key={l.to} to={l.to} end={l.end}>
                    {l.label}
                  </NavLink>
              ))}
            </nav>
          </div>
        </header>

        <main className="container">
          <Routes>
            <Route path="/" element={<Accounts />} />
            <Route path="*" element={<p>Page not found.</p>} />
              <Route path="/open" element={<OpenAccount />}/>
              <Route path="/transact" element={<Transact />} />
              <Route path="/transfer" element={<Transfer />} />
              <Route path="/statement" element={<Statement />} />
              <Route path="/statement/:accountNumber" element={<Statement />} />

          </Routes>
        </main>
      </>
  )
}