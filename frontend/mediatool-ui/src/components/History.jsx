
import { useEffect, useState } from "react";

function History() {

    const [history, setHistory] = useState([]);
    const [search, setSearch] = useState("");
    const [sortOrder, setSortOrder] = useState("newest");
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    // Fetch History
    const fetchHistory = async () => {
        try {
            const response = await fetch(
                "http://localhost:8080/api/url/history"
            );

            if (!response.ok) {
                throw new Error("Failed to fetch history");
            }

            const data = await response.json();
            setHistory(data);

        } catch (error) {
            setError(error.message);
        } finally {
            setLoading(false);
        }
    };

    useEffect(() => {
        fetchHistory();
    }, []);

    // Delete History
    const deleteHistory = async (id) => {
        if (!window.confirm("Delete this URL?")) return;

        try {
            const response = await fetch(
                `http://localhost:8080/api/url/history/${id}`,
                { method: "DELETE" }
            );

            if (!response.ok) {
                throw new Error("Delete failed");
            }

            setHistory(prev => prev.filter(item => item.id !== id));

        } catch (error) {
            alert(error.message);
        }
    };

    // Update History
    const updateHistory = async (item) => {
        const newUrl = window.prompt("Enter new URL:", item.url);

        if (newUrl === null || !newUrl.trim()) return;

        try {
            const response = await fetch(
                `http://localhost:8080/api/url/history/${item.id}`,
                {
                    method: "PUT",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    body: JSON.stringify({
                        url: newUrl.trim(),
                        valid: true,
                        message: "URL updated successfully"
                    })
                }
            );

            if (!response.ok) {
                throw new Error("Update failed");
            }

            const updatedData = await response.json();

            setHistory(prev =>
                prev.map(oldItem =>
                    oldItem.id === item.id ? updatedData : oldItem
                )
            );

        } catch (error) {
            alert(error.message);
        }
    };

    // Search and Sorting
    const filteredHistory = history
        .filter(item =>
            item.url.toLowerCase().includes(search.toLowerCase())
        )
        .sort((a, b) =>
            sortOrder === "newest" ? b.id - a.id : a.id - b.id
        );

    if (loading) return <p>Loading History...</p>;
    if (error) return <p>{error}</p>;

    return (
        <div className="history-container">

            <h2>URL History Dashboard</h2>

            <p>Total Records: {history.length}</p>

            <div className="history-controls">

                <input
                    type="text"
                    placeholder="Search URL..."
                    value={search}
                    onChange={e => setSearch(e.target.value)}
                />

                <select
                    value={sortOrder}
                    onChange={e => setSortOrder(e.target.value)}
                >
                    <option value="newest">Newest First</option>
                    <option value="oldest">Oldest First</option>
                </select>

            </div>

            <div className="history-table-wrapper">

                <table className="history-table">

                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>URL</th>
                            <th>Status</th>
                            <th>Message</th>
                            <th>Actions</th>
                        </tr>
                    </thead>

                    <tbody>

                        {filteredHistory.length === 0 ? (

                            <tr>
                                <td colSpan="5">No Records Found</td>
                            </tr>

                        ) : (

                            filteredHistory.map(item => (

                                <tr key={item.id}>

                                    <td>{item.id}</td>

                                    <td>{item.url}</td>

                                    <td>
                                        {item.valid ? "Valid" : "Invalid"}
                                    </td>

                                    <td>{item.message}</td>

                                    <td>
                                        <button
                                            onClick={() => updateHistory(item)}
                                        >
                                            Edit
                                        </button>

                                        <button
                                            onClick={() => deleteHistory(item.id)}
                                        >
                                            Delete
                                        </button>
                                    </td>

                                </tr>

                            ))

                        )}

                    </tbody>

                </table>

            </div>

        </div>
    );
}

export default History;
