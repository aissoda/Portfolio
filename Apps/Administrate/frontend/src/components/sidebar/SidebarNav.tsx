import SidebarGroup from "./SidebarGroup.tsx";
import { sidebarSection} from "../../config/sidebarNavigation.ts";

type SidebarNavProps = {
    collapsed : boolean
};

export default function SidebarNav({ collapsed }: SidebarNavProps){

    const currentPath = window.location.pathname;

    return(
        <nav className = "sidebar-nav" aria-label="Main navigation">
            {sidebarSection.map(((section,index) =>
            <SidebarGroup key={section.label ?? section.items[0]?.href ?? `section-${index}`} section={section} collapsed={collapsed} currentPath={currentPath}/>
            ))}
        </nav>
    )
}