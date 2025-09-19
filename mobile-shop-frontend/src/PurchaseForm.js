import React, { useState } from "react"; 
import axios from "axios"; 
function PurchaseForm() { 
const [mobileId, setMobileId] = useState(""); 
const [customerName, setCustomerName] = useState(""); 
const [quantity, setQuantity] = useState(1); 
const [message, setMessage] = useState(""); 
const handlePurchase = () => { 
axios.post("http://localhost:9999/api/mobiles/purchase", { 
mobileId, 
customerName, 
quantity 
}) 
.then(res => setMessage(res.data)) 
.catch(err => { 
if (err.response && err.response.data) { 
setMessage(JSON.stringify(err.response.data)); 
} else { 
setMessage("Error: " + err.message); 
} 
}); 
}; 
return ( 
<div className="border p-4 rounded"> 
<h2 className="text-xl font-semibold mb-2">Purchase Mobile</h2> 
<input type="number" placeholder="Mobile ID" 
value={mobileId} onChange={e => setMobileId(e.target.value)} 
className="border p-2 w-full mb-2" /> 
<input type="text" placeholder="Your Name" 
value={customerName} onChange={e => 
setCustomerName(e.target.value)} 
className="border p-2 w-full mb-2" /> 
<input type="number" placeholder="Quantity" 
value={quantity} onChange={e => setQuantity(e.target.value)} 
className="border p-2 w-full mb-2" /> 
<button onClick={handlePurchase} 
className="bg-blue-500 text-white p-2 rounded w-full"> 
Purchase 
</button> 
{message && <p className="mt-3 text-green
600">{message}</p>} 
</div> 
); 
} 
export default PurchaseForm;