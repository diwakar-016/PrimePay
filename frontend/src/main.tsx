import React from 'react';
import ReactDOM from 'react-dom/client';
import { CssBaseline, ThemeProvider, createTheme } from '@mui/material';
import { BrowserRouter } from 'react-router-dom';
import App from './App';
import './styles.css';

const theme = createTheme({
  palette: { mode: 'light', primary: { main: '#175cd3', dark: '#10213d' }, secondary: { main: '#0e9384' }, background: { default: '#f5f7fb', paper: '#ffffff' }, success: { main: '#16845b' }, warning: { main: '#b54708' }, error: { main: '#b42318' } },
  typography: { fontFamily: 'Inter, ui-sans-serif, system-ui, -apple-system, BlinkMacSystemFont, "Segoe UI", sans-serif', h4: { fontWeight: 700, letterSpacing: '-0.035em' }, h5: { fontWeight: 700, letterSpacing: '-0.025em' }, button: { textTransform: 'none', fontWeight: 600 } },
  shape: { borderRadius: 12 }, components: { MuiCard: { styleOverrides: { root: { border: '1px solid #e8edf5', boxShadow: '0 4px 18px rgba(16, 33, 61, 0.045)' } } }, MuiButton: { defaultProps: { disableElevation: true } }, MuiTableCell: { styleOverrides: { head: { color: '#667085', fontWeight: 650, background: '#f8fafc' } } } }
});

ReactDOM.createRoot(document.getElementById('root')!).render(<React.StrictMode><ThemeProvider theme={theme}><CssBaseline /><BrowserRouter><App /></BrowserRouter></ThemeProvider></React.StrictMode>);
