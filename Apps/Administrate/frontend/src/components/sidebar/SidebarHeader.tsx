import {
    SquareLetterXIcon,
    PanelLeftOpenIcon
} from "lucide-react";

import  administrateIcon from "../../assets/administrateicon.png";

type SidebarHeaderProps ={
    collapsed: boolean;
    onToggle:() => void;
}

export default function SidebarHeader({collapsed , onToggle}: SidebarHeaderProps){
    return (
        <header className="sidebar-header">
            <a
                href="/dashboard"
                className="sidebar-brand"
                aria-label="Administrate"
            >
                {/*ΛDMINISTRΛTE*/}
                <img
                    src={administrateIcon}
                    alt= "Admininstrate"
                    className="sidebar-logo"
                />

            </a>

            <button
                type="button"
                className="sidebar-toggle"
                onClick={onToggle}
                aria-expanded={!collapsed}
                aria-label={collapsed ? "Expand" : "Collapse"}
            >
                {collapsed ? <PanelLeftOpenIcon size={28}/> : <SquareLetterXIcon size={28}/> }
            </button>
        </header>
    );
}
