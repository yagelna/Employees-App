import { useEffect, useState, useCallback } from 'react'
import EmployeesTable from './components/EmployeesTable'
import EmployeeForm from './components/EmployeeForm'
import AxiosInstance from './AxiosInstance'
import './App.css'

function App() {
  const [employees, setEmployees] = useState([])
  const [loading, setLoading] = useState(false)
  const [submitting, setSubmitting] = useState(false)
  const [showForm, setShowForm] = useState(false)
  const [editing, setEditing] = useState(null);
  const [msg, setMsg] = useState(null)
  const [searchEmail, setSearchEmail] = useState('');
  const [searching, setSearching] = useState(false);

  const openCreateForm = () => {
    setEditing(null);
    setShowForm(true);
  };

  const openEditForm = (employee) => {
    setEditing(employee);
    setShowForm(true);
  };

  const closeForm = () => {
    setShowForm(false);
    setEditing(null);
  };

  const handleSubmit = async (formData, isEdit) => {
    setSubmitting(true);
    try {
      if (isEdit && editing) {
        await AxiosInstance.put(`/employees/${editing.id}`, formData);
        setMsg({ type: 'success', text: 'Employee updated successfully' })
      } else {
        await AxiosInstance.post('/employees', formData);
        setMsg({ type: 'success', text: 'Employee created successfully' });
      }
      await fetchEmployees();
    } catch (error) {
      console.error("Failed to submit form:", error);
      setMsg({ type: 'danger', text: "Failed to submit form" });
    } finally {
      closeForm();
      setSubmitting(false);
      setTimeout(() => setMsg(null), 2500);
    }
  };

  const fetchEmployees = useCallback(async () => {
    setLoading(true)
    try {
      const response = await AxiosInstance.get('/employees')
      setEmployees(response.data)
      console.log(response.data)
    } catch (e) {
      console.error("Failed to fetch employees:", e)
      setEmployees([])
    } finally {
      setLoading(false)
    }
  }, [])

  useEffect(() => {
    fetchEmployees()
  }, [fetchEmployees])

  const handleFindByEmail = async () => {
    setSearching(true);
    try {
      const response = await AxiosInstance.get(`/employees?email=${searchEmail}`);
      // should return json of employee -> check if its list and set accordingly
      const data = Array.isArray(response.data) ? response.data : (response.data ? [response.data] : []);
      setEmployees(data);
      setMsg({ type: 'info', text: "Search results updated" });
    } catch (error) {
      console.error("Failed to find employee by email:", error);
      setMsg({ type: 'danger', text: "Failed to find employee by email" });
      setEmployees([]);
    } finally {
      setSearching(false);
      setTimeout(() => setMsg(null), 2500);
    }
  };

  return (
    <div className='app-container'>
      <h1>Employees App</h1>
      <div className="m-3 pt-3">
          <button className="btn btn-primary me-2" onClick={fetchEmployees}>Refresh</button>
          <button className="btn btn-primary" onClick={openCreateForm}>+ Add Employee</button>
      </div>
      <div className="input-group">
            <input
              type="text"
              className="form-control"
              placeholder="Search by email"
              value={searchEmail}
              onChange={(e) => setSearchEmail(e.target.value)}
            />
            <button className="btn btn-outline-primary" onClick={handleFindByEmail} disabled={searching}>
              {searching ? "Searching..." : "Search"}
            </button>
          </div>

      {msg && <div className={`alert alert-${msg.type} m-3`}>{msg.text}</div>}

      <EmployeesTable
        employees={employees}
        loading={loading}
        onEdit={openEditForm}
      />
      { showForm && (
        <EmployeeForm
          show={showForm}
          employee={editing}
          onSubmit={handleSubmit}
          onClose={closeForm}
          submitting={submitting}
        />
      )}
    </div>
  )
}

export default App