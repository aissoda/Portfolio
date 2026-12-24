import { useEffect, useState } from "react";

const STORAGE_KEY = "administrate.sidebar.collapsed"

export function useSidebar(){

    const [collapsed, setCollapsed] = useState<boolean>(() => {
        try{
            return localStorage.getItem(STORAGE_KEY) === "true";
        } catch {
            return false
        }
    });

    useEffect(() =>{
        try {
            localStorage.setItem(
                STORAGE_KEY,
                String(collapsed)
            );
        } catch {
            // Keep the sidebar functional when storage is unavailable.
        }
    }, [collapsed]);

    function toggleSidebar(){
        setCollapsed(previous => !previous);
    }

    return {
        collapsed,
        toggleSidebar
    };
}