import lake from '../assets/lake.jpg';
import TourismChatbot from './TourismChatbot';

const Main = () => {
  return (
    <div className="flex h-screen bg-gray-100">
      {/* Left side - Lake image + overlay content */}
      <div className="relative flex-1 flex items-center justify-center overflow-hidden">
        <img
          src={lake}
          alt="Lake"
          className="absolute inset-0 w-full h-full object-cover"
        />
        <div className="relative z-10 bg-black bg-opacity-40 p-10 rounded-lg max-w-md text-white">
          <h1 className="text-4xl font-bold mb-4 leading-tight">
            Welcome to the Travel Chatbot
          </h1>
          <p className="mb-6 text-lg">
            Your AI-powered travel assistant for planning your next adventure.
          </p>
          <button className="bg-blue-600 px-6 py-2 rounded-md font-semibold hover:bg-blue-700 transition">
            Start Chat
          </button>
        </div>
      </div>

      {/* Right side - Chatbot */}
      <div className="w-[400px]">
        <TourismChatbot />
      </div>
    </div>
  );
};

export default Main;
