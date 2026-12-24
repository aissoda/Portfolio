import React from "react";
import { createRoot } from "react-dom/client";
import Sidebar from "../components/sidebar/Sidebar";
import '../styles/sidebar.css';

const rootElement = document.getElementById('sidebar-root');

if (rootElement){
    createRoot(rootElement).render(
        <React.StrictMode>
            <Sidebar
                csrfToken={rootElement.dataset.csrfToken}
                csrfParameter={rootElement.dataset.csrfParam ?? "_csrf"
            }
            />
        </React.StrictMode>
    )
}

