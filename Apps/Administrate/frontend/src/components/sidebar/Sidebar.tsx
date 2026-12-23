import { sidebarSection} from "../../config/sidebarNavigation.ts";
import type { SidebarItem} from "./sidebar.types.ts";

function isActive(item: SidebarItem): boolean{
    const currentPath = window.location.pathname;

    return (
        currentPath === item.href || currentPath.startsWith(`${item.href}`)
    )
}