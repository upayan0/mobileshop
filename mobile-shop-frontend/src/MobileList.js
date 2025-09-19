import React, { useEffect, useState } from "react"; 
import axios from "axios"; 
function MobileList() { 
const [mobiles, setMobiles] = useState([]); 
useEffect(() => { 
axios.get("http://localhost:9999/api/mobiles") 
.then(res => setMobiles(res.data)) 
.catch(err => console.error(err)); 
}, []); 
return ( 
<div className="mb-6"> 
<h2 className="text-xl font-semibold">Available Mobiles</h2> 
<ul className="mt-2"> 
{mobiles.map(m => ( 
<li key={m.id} className="border p-2 rounded mb-2"> 
{m.brand} {m.model} - ₹{m.price} ({m.stock} in stock) 
</li> 
))} 
</ul> 
</div> 
); 
} 
export default MobileList;