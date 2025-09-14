import { TbMessageChatbotFilled } from "react-icons/tb";


const Navbar = () => {
  return (
    <nav className="bg-blue-600 px-6 py-4 ">
      
    
      <div className="flex items-center gap-3">
        <TbMessageChatbotFilled className="text-white text-4xl"/>
        <h1 className="text-white text-xl font-bold">Tourism Chatbot</h1>
        
      </div>

      
    </nav>
  );
};

export default Navbar;
