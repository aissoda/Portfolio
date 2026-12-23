import type {
    SidebarItem as SidebarItemData
} from "./sidebar.types";

type SidebarItemProps = {
    item: SidebarItemData;
    collapsed: boolean;
    currentPath: string;
};

export default function SidebarItem({item,collapsed,currentPath}: SidebarItemProps){
    const Icon = item.icon;

    const isActive =
        currentPath === item.href ||
        currentPath.startsWith(`${item.href}/`);

    return (
        <li className="sidebar-item">
            <a
                href={item.href}
                className={`sidebar-link ${ isActive? "is-active" : ""}`}
                aria-current={isActive ? "page" : undefined}
                aria-label={item.label}>

                <Icon size={21} strokeWidth={1.8} aria-hidden={true}/>

                {!collapsed && (<span className="sidebar-label">{item.label}</span> )}

            </a>
        </li>
    )
}