import React from "react"; 
import MobileList from "./MobileList"; 
import PurchaseForm from "./PurchaseForm"; 
function App() { 
return ( 
<div className="p-8"> 
<h1 className="text-2xl font-bold text-center mb-6">       
Mobile Shop</h1> 
<MobileList /> 
<PurchaseForm /> 
</div> 
); 
} 
export default App; 