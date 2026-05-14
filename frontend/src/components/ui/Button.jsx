import './Button.css';

// This component accepts 'props' so you can change its text, click behavior, and style
const Button = ({ children, onClick, variant = 'primary', className = '', type = 'button' }) => {
    return (
        <button 
            type={type} 
            className={`custom-btn btn-${variant} ${className}`} 
            onClick={onClick}
        >
            {children}
        </button>
    );
};

export default Button;