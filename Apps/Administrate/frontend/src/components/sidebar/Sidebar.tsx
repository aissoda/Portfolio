import SidebarHeader from "./SidebarHeader.tsx";
import SidebarNav from "./SidebarNav.tsx";
import SidebarFooter from "./SidebarFooter.tsx";
import { useSidebar} from "../../hooks/useSidebar.ts";

type SidebarProps = {
    csrfToken?: string;
    csrfParameter : string;
    userName: string;
    userEmail: string;
};

export default function Sidebar({csrfToken,csrfParameter,userName,userEmail}:SidebarProps){

    const {collapsed, toggleSidebar}= useSidebar();

    return(
        <aside className="sidebar" data-collapsed={collapsed}>
            <SidebarHeader
                collapsed={collapsed}
                onToggle={toggleSidebar}
            />

            <SidebarNav
                collapsed={collapsed}
            />

            <SidebarFooter
                collapsed={collapsed}
                csrfToken={csrfToken}
                csrfParameter={csrfParameter}
                userName={userName}
                userEmail={userEmail}
            />
        </aside>
    )
}