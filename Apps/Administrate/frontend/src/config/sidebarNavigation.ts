import {
    House,
    Wallet,
    Box,
    Person,
    Settings
} from "lucide-react";

import type {SidebarSection} from "../components/sidebar/sidebar.types.ts";

export const sidebarSection: SidebarSection[] = [
    {
        items: [
            {
                label:"Home",
                icon: House,
                href: "/dashboard",
                description: "Monitor dashboard tasks."
            },
            {
                label:"Applications",
                icon: Box,
                href:"/apps",
                description: "Manage applications"
            },
            {
                label:"Payment",
                icon: Wallet,
                href:"/payment",
                description: "Manage user payments"
            },
            {
                label:"Users",
                icon: Person,
                href:"/usersettings",
                description: "Manage users"
            },
            {
                label:"Settings",
                icon: Settings,
                href:"/settings",
                description: "Manage settings"
            },
        ]
    }
]